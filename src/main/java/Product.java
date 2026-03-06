/**
 * Represents a product in the store.
 */

public class Product {
    private final String name;
    private final double price;
    private int stock;
    private final String category;
    private double discount;

    public Product(String name, double price, int stock, String category, double discount) {
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
        this.discount = 0; //default to no discount 
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getName() { return name; }
    public double getPrice() { return price * (1-discount); } //applies discount
    public int getStock() { return stock; }
    public void reduceStock(int quantity) { stock -= quantity; }
    public String getCategory() { return category; }
    @Override
    public String toString() {
        String discText = discount > 0 ? String.format(" (%.0f%% off)", discount * 100) : "";
        return name + " - $" + String.format("%.2f", getPrice()) + discText + " [" + stock + " in stock]";
    }
}