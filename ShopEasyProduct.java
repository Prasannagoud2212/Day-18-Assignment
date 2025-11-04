package com.codegnan.oopexamples;

import java.util.Scanner;

public class ShopEasyProduct {
	    String name;
	    double price;
	    int quantity;

	    // Constructor
	    ShopEasyProduct(String n, double p, int q) {
	        name = n;
	        price = p;
	        quantity = q;
	    }

	    // Method to display product details
	    void displayProduct() {
	        System.out.printf("Product: %s, Price: %.2f, Quantity: %d\n", name, price, quantity);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        String name = sc.nextLine();
	        double price = sc.nextDouble();
	        int quantity = sc.nextInt();

	        if (name.equals("")) {
	            System.out.println("Error: Name cannot be empty");
	        } else if (price <= 0) {
	            System.out.println("Error: Price must be positive");
	        } else if (quantity < 0) {
	            System.out.println("Error: Quantity must be non-negative");
	        } else {
	            ShopEasyProduct p = new ShopEasyProduct(name, price, quantity);
	            p.displayProduct();
	        }

	        sc.close();
	    }
	}


