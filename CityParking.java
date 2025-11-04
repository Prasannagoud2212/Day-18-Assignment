package com.codegnan.oopexamples;

import java.util.Scanner;

public class CityParking {
	    String type;
	    String license;
	    int hours;

	    // Constructor
	    CityParking(String t, String l, int h) {
	        type = t;
	        license = l;
	        hours = h;
	    }

	    // Method to display vehicle details
	    void displayVehicle() {
	        System.out.println("Type: " + type + ", License: " + license + ", Hours Parked: " + hours);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        String type = sc.nextLine();
	        String license = sc.nextLine();
	        int hours = sc.nextInt();

	        if (type.equals("")) {
	            System.out.println("Error: Type cannot be empty");
	        } else if (license.equals("")) {
	            System.out.println("Error: License plate cannot be empty");
	        } else if (hours < 0) {
	            System.out.println("Error: Hours parked must be non-negative");
	        } else {
	            CityParking v = new CityParking(type, license, hours);
	            v.displayVehicle();
	        }

	        sc.close();
	    }
	}


