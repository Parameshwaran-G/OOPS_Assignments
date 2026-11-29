import java.util.Scanner;

class Product {
    int productId;
    String productName;
    double price;

    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    // To be overridden by derived classes
    double calculateDiscount() {
        return 0.0;
    }
}

class ElectronicsProduct extends Product {

    ElectronicsProduct(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    @Override
    double calculateDiscount() {
        return price * 12 / 100;
    }
}

class ClothingProduct extends Product {

    ClothingProduct(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    @Override
    double calculateDiscount() {
        return price * 20 / 100;
    }
}

class GroceryProduct extends Product {

    GroceryProduct(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    @Override
    double calculateDiscount() {
        return price * 5 / 100;
    }
}

public class ProductPricingSystem {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int productType = sc.nextInt();
            int productId = sc.nextInt();
            String productName = sc.next();
            double price = sc.nextDouble();

            Product product; // base class reference -> runtime polymorphism

            if (productType == 1) {
                product = new ElectronicsProduct(productId, productName, price);
            } else if (productType == 2) {
                product = new ClothingProduct(productId, productName, price);
            } else {
                product = new GroceryProduct(productId, productName, price);
            }

            double discount = product.calculateDiscount(); // resolved at runtime
            double finalPrice = product.price - discount;

            System.out.println("Product ID: " + product.productId);
            System.out.println("Product Name: " + product.productName);
            System.out.printf("Discount: %.2f%n", discount);
            System.out.printf("Final Price: %.2f%n", finalPrice);
        }
    }
}