import java.util.ArrayList;
import java.util.Scanner;
/**
 * Represents the store with products and shopping cart functionality.
 */
public class Store {
    private final ArrayList<Product> products = new ArrayList<>();
    private final ArrayList<Product> cart = new ArrayList<>();
    private final ArrayList<Integer> cartQuanities = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    private final String userName;


    public Store(String userName) {
        this.userName = userName;
        products.add(new Product("Animal Feed", 29.99, 100, "Feed", 0));
        products.add(new Product("Eggs", 3.99, 200, "Dairy", 0));
        products.add(new Product("Hatchery equipment", 199.99, 50, "Equipment", 0));

        products.get(0).setDiscount(0.1); // 10% off on Animal Feed

    }


    public void showMenu() {
        boolean quit = false;
        while (!quit) {
            System.out.println("\nWelcome to ORDR! Please select an option: ");
            System.out.println("1. Show Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Quit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> showProducts();
                case 2 -> addToCart();
                case 3 -> viewCart();
                case 4 -> checkout();
                case 5 -> {
                    quit = true;
                    System.out.println("Thank you for shopping with us!");
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void showProducts() {
        System.out.println("\nAvailable Products:");
        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + ". " + products.get(i));
        }
    }

    private void addToCart() {
        showProducts();
        System.out.print("Enter product number to add to cart: ");
        int productNumber = scanner.nextInt();
        if (productNumber > 0 && productNumber <= products.size()) {
            Product selectedProduct = products.get(productNumber - 1);
            System.out.print("Enter quantity: ");
            int quantity = scanner.nextInt();
            if (quantity > 0 && quantity <= selectedProduct.getStock()) {
                int index = cart.indexOf(selectedProduct);
                if (index >= 0) {
                    cartQuanities.set(index, cartQuanities.get(index) + quantity);
                } else {
                    cart.add(selectedProduct);
                    cartQuanities.add(quantity);
                }
                selectedProduct.reduceStock(quantity);
                System.out.println("Added " + quantity + " of " + selectedProduct.getName() + " to cart.");
             } else {
                System.out.println("Invalid quantity. Please try again.");
            }
        } else {
            System.out.println("Invalid product number. Please try again.");
        }
    }

    public void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("\nYour cart is empty.");
        } else {
            System.out.println("\nYour Cart:");
            for (int i = 0; i < cart.size(); i++) {
                Product product = cart.get(i);
                int quantity = cartQuanities.get(i);
                System.out.println((i + 1) + ". " + product.getName() + " - $" + String.format("%.2f", product.getPrice()) + " x " + quantity);
            }
        }
    }
    private void checkout() {
        if (cart.isEmpty()) {
            System.out.println("\nYour cart is empty. Add items before checking out.");
        } else {
            double total = 0;
            System.out.println("\nCheckout Summary:");
            for (int i = 0; i < cart.size(); i++) {
                Product product = cart.get(i);
                int quantity = cartQuanities.get(i);
                double itemTotal = product.getPrice() * quantity;
                total += itemTotal;
                System.out.println((i + 1) + ". " + product.getName() + " - $" + String.format("%.2f", product.getPrice()) + " x " + quantity + " = $" + String.format("%.2f", itemTotal));
            }
            System.out.println("Total: $" + String.format("%.2f", total));
            System.out.println("Thank you for your purchase, " + userName + "!");
            cart.clear();
            cartQuanities.clear();
        }

    }
}