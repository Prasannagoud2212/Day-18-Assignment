package com.codegnan.oopexamples;

import java.util.Scanner;

public class SkyHighAirLines {
	    String flightNumber;
	    String destination;
	    double fare;

	    // Constructor
	    SkyHighAirLines(String f, String d, double fr) {
	        flightNumber = f;
	        destination = d;
	        fare = fr;
	    }

	    // Method to display flight details
	    void displayFlight() {
	        System.out.printf("Flight: %s, Destination: %s, Fare: %.2f\n", flightNumber, destination, fare);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        String flightNumber = sc.nextLine();
	        String destination = sc.nextLine();
	        double fare = sc.nextDouble();

	        if (flightNumber.equals("")) {
	            System.out.println("Error: Flight number cannot be empty");
	        } else if (destination.equals("")) {
	            System.out.println("Error: Destination cannot be empty");
	        } else if (fare <= 0) {
	            System.out.println("Error: Fare must be positive");
	        } else {
	            SkyHighAirLines flight = new SkyHighAirLines(flightNumber, destination, fare);
	            flight.displayFlight();
	        }

	        sc.close();
	    }
	}


