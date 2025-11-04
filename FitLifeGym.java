package com.codegnan.oopexamples;

import java.util.Scanner;

public class FitLifeGym {
	    String name;
	    int steps;
	    double calories;

	    // Constructor
	    FitLifeGym(String name, int steps, double calories) {
	        this.name = name;
	        this.steps = steps;
	       this.calories = calories;
	    }

	    // Method to display workout details
	    void displayWorkout() {
	        System.out.printf("User: %s, Steps: %d, Calories Burned: %.2f\n", name, steps, calories);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        String name = sc.nextLine();
	        int steps = sc.nextInt();
	        double calories = sc.nextDouble();

	        if (name.equals("")) {
	            System.out.println("Error: Name cannot be empty");
	        } else if (steps < 0) {
	            System.out.println("Error: Steps must be non-negative");
	        } else if (calories < 0) {
	            System.out.println("Error: Calories burned must be non-negative");
	        } else {
	            FitLifeGym user = new FitLifeGym(name, steps, calories);
	            user.displayWorkout();
	        }

	        sc.close();
	    }
	

	
	}


