import java.util.*;
class ProductService{
ProductRepository repo=new ProductRepository();
void create(Product p) throws Exception {

    ArrayList<Product> list = repo.read();

    for (Product x : list) {
        if (x.getId() == p.getId()) {
            System.out.println("ID Already Exists!");
            return;
        }
    }

    repo.save(p);
    System.out.println("Product Created!");
}
void read() throws Exception {

    ArrayList<Product> list = repo.read();

    if (list.isEmpty()) {
        System.out.println("No Products Found!");
        return;
    }

    for (Product p : list) {
        System.out.println(p);
    }
}
void update(int id, String name, double price,
            int category, int stock) throws Exception {

    ArrayList<Product> list = repo.read();
    boolean found = false;

    for (Product p : list) {

        if (p.getId() == id) {

            p.setName(name);
            p.setPrice(price);
            p.setCategory(category);
            p.setStock(stock);

            found = true;
            break;
        }
    }

    repo.writeAll(list);

    System.out.println(found ?
        "Product Updated!" : "Product Not Found!");
}
void delete(int id) throws Exception {

    ArrayList<Product> list = repo.read();
    boolean found = false;

    for (int i = 0; i < list.size(); i++) {

        if (list.get(i).getId() == id) {

            list.remove(i);
            found = true;
            break;
        }
    }

    repo.writeAll(list);

    System.out.println(found ?
        "Product Deleted!" : "Product Not Found!");
}
}