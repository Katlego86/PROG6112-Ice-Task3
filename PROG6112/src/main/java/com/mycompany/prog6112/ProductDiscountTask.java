package com.mycompany.prog6112;

// Abstract parent class
abstract class Product {

    private String name;
    private double price;

    // Constructor used to initialise the product details
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Returns the product name
    public String getName() {
        return name;
    }

    // Returns the original product price
    public double getPrice() {
        return price;
    }

    // Each subclass must calculate its own discounted price
    public abstract double getDiscountedPrice();
}

// Clothing receives a 10% discount
class Clothing extends Product {

    public Clothing(String name, double price) {
        super(name, price);
    }

    @Override
    public double getDiscountedPrice() {
        return getPrice() * 0.90;
    }
}

// Electronics receives a 5% discount
class Electronics extends Product {

    public Electronics(String name, double price) {
        super(name, price);
    }

    @Override
    public double getDiscountedPrice() {
        return getPrice() * 0.95;
    }
}

// Main class used to test the products
public class ProductDiscountTask {

    public static void main(String[] args) {

        // An array that stores different types of products
        Product[] products = {
            new Clothing("Jacket", 1000.00),
            new Clothing("T-Shirt", 300.00),
            new Electronics("Laptop", 15000.00),
            new Electronics("Cell Phone", 8000.00)
        };

        System.out.println("Discounted Product Prices");
        System.out.println("-------------------------");

        // Polymorphism calls the correct discount method for each product
        for (Product product : products) {
            System.out.printf(
                    "%s: Original price = R%.2f, Discounted price = R%.2f%n",
                    product.getName(),
                    product.getPrice(),
                    product.getDiscountedPrice()
            );
        }
    }
}