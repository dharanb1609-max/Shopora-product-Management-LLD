import java.io.*;
import java.util.*;
class ProductRepository {
    String file = "products.dat";
    void save(Product p) throws Exception {
        ArrayList<Product> list = read();
        list.add(p);
        writeAll(list);
        System.out.println("Product Saved Successfully!");
    }
    ArrayList<Product> read() throws Exception {
        File f = new File(file);
        if (!f.exists()) {
            return new ArrayList<Product>();
        }
        ObjectInputStream ois =
            new ObjectInputStream(
                new FileInputStream(file));
        ArrayList<Product> list =
            (ArrayList<Product>) ois.readObject();
        ois.close();
        return list;
    }
    void writeAll(ArrayList<Product> list)
            throws Exception {
        ObjectOutputStream oos =
            new ObjectOutputStream(
                new FileOutputStream(file));
        oos.writeObject(list);
        oos.close();
    }
}