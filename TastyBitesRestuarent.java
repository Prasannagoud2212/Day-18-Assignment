package com.codegnan.oopexamples;

public class TastyBitesRestuarent {
	    String name;
	    double price;
	    String category;

	    // Constructor
	    TastyBitesRestuarent(String n, double p, String c) {
	        name = n;
	        price = p;
	        category = c;
	    }

	    // Method to display menu item details
	    void displayItem() {
	        System.out.println("Item: " + name + ", Price: " + price + ", Category: " + category);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        String name = sc.nextLine();
	        double price = sc.nextDouble();
	        sc.nextLine(); // consume the leftover newline
	        String category = sc.nextLine();

	        if (name.equals("")) {
	            System.out.println("Error: Name cannot be empty");
	        } else if (price <= 0) {
	            System.out.println("Error: Price must be positive");
	        } else if (category.equals("")) {
	            System.out.println("Error: Category cannot be empty");
	        } else {
	        	TastyBitesRestuarent item = new TastyBitesRestuarent(name, price, category);
	            item.displayItem();
	        }

	        sc.close();
	    }
	}

