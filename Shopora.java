import java.util.*;

public class Shopora {

    static Scanner sc = new Scanner(System.in);

    static ProductService service = new ProductService();

    public static void main(String[] args) throws Exception {

        while (true) {

            System.out.println("\n================================");
            System.out.println("     SHOPORA PRODUCT CATALOG");
            System.out.println("================================");
            System.out.println("1. Create Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.println("================================");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:

                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Product Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Category ID: ");
                    int category = sc.nextInt();

                    System.out.print("Enter Stock Quantity: ");
                    int stock = sc.nextInt();

                    if (price < 0 || stock < 0) {
                        System.out.println("Invalid Details!");
                        break;
                    }

                    Product p = new Product(
                        id, name, price, category, stock
                    );

                    service.create(p);

                    break;
                case 2:

                    service.read();

                    break;

                case 3:

                    System.out.print("Enter Product ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Product Name: ");
                    String uname = sc.nextLine();

                    System.out.print("Enter New Price: ");
                    double uprice = sc.nextDouble();

                    System.out.print("Enter New Category ID: ");
                    int ucategory = sc.nextInt();

                    System.out.print("Enter New Stock Quantity: ");
                    int ustock = sc.nextInt();

                    if (uprice < 0 || ustock < 0) {
                        System.out.println("Invalid Details!");
                        break;
                    }

                    service.update(
                        uid, uname, uprice, ucategory, ustock
                    );

                    break;
                case 4:

                    System.out.print("Enter Product ID: ");
                    int did = sc.nextInt();

                    service.delete(did);

                    break;

                case 5:

                    System.out.println(
                        "Thank You for Using SHOPORA!"
                    );

                    sc.close();

                    return;


                default:

                    System.out.println("Invalid Choice!");

            }
        }
    }
}