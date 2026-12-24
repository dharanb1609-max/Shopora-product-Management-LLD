import java.io.Serializable;
class Product implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String name;
    private double price;
    private int category;
    private int stock;
    Product(int id, String name, double price,
            int category, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.stock = stock;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public int getCategory() {
        return category;
    }
    public int getStock() {
        return stock;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setCategory(int category) {
        this.category = category;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    public String toString() {
        return id + "," + name + "," + price +
               "," + category + "," + stock;
    }
}