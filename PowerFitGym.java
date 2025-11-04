package com.codegnan.oopexamples;

import java.util.Scanner;

public class PowerFitGym {
	    String memberName;
	    String planType;
	    double monthlyFee;

	    // Constructor
	    PowerFitGym(String n, String p, double f) {
	        memberName = n;
	        planType = p;
	        monthlyFee = f;
	    }

	    // Method to display membership details
	    void displayMembership() {
	        System.out.println("Member: " + memberName + ", Plan: " + planType + ", Fee: " + monthlyFee);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        String name = sc.nextLine();
	        String plan = sc.nextLine();
	        double fee = sc.nextDouble();

	        if (name.equals("")) {
	            System.out.println("Error: Name cannot be empty");
	        } else if (plan.equals("")) {
	            System.out.println("Error: Plan type cannot be empty");
	        } else if (fee <= 0) {
	            System.out.println("Error: Fee must be positive");
	        } else {
	            PowerFitGym m = new PowerFitGym(name, plan, fee);
	            m.displayMembership();
	        }

	        sc.close();
	    }
	}


