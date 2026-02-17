import java.util.*;

class Product {
    int id;
    String name;
    double price;
    int stock;

    public Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Price: ₹" + price +
                ", Stock: " + stock;
    }
}

class CartItem {
    Product product;
    int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotal() {
        return product.price * quantity;
    }
}

public class InventoryManagementSystem {

    static HashMap<Integer, Product> inventory = new HashMap<>();
    static ArrayList<CartItem> cart = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== INVENTORY & BILLING SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products (Sorted by Price)");
            System.out.println("3. Add to Cart");
            System.out.println("4. Generate Bill");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    viewProducts();
                    break;
                case 3:
                    addToCart();
                    break;
                case 4:
                    generateBill();
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Stock Quantity: ");
        int stock = sc.nextInt();

        inventory.put(id, new Product(id, name, price, stock));
        System.out.println("Product added successfully!");
    }

    static void viewProducts() {
        List<Product> productList = new ArrayList<>(inventory.values());

        Collections.sort(productList, Comparator.comparingDouble(p -> p.price));

        for (Product p : productList) {
            System.out.println(p);
            if (p.stock <= 5) {
                System.out.println("⚠ Low Stock Alert!");
            }
        }
    }

    static void addToCart() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        Product product = inventory.get(id);

        if (product == null) {
            System.out.println("Product not found!");
            return;
        }

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        if (qty > product.stock) {
            System.out.println("Insufficient stock!");
            return;
        }

        cart.add(new CartItem(product, qty));
        product.stock -= qty;

        System.out.println("Added to cart successfully!");
    }

    static void generateBill() {
        double total = 0;

        System.out.println("\n===== BILL =====");

        for (CartItem item : cart) {
            System.out.println(item.product.name +
                    " x " + item.quantity +
                    " = ₹" + item.getTotal());
            total += item.getTotal();
        }

        // Dynamic discount logic
        if (total > 5000) {
            total *= 0.9; // 10% discount
            System.out.println("🎉 10% Discount Applied!");
        }

        System.out.println("Total Amount: ₹" + total);

        cart.clear();
    }
}
