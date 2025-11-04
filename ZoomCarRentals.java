package com.codegnan.oopexamples;

import java.util.Scanner;

public class ZoomCarRentals {
	String brand;
	String model;
	double price;
	ZoomCarRentals(String brand, String model, double price){
		this.brand = brand;
		 this.model = model;
	     this.price = price;
	}
	//Method to display car details
	void displayCarInfo() {
		System.out.println("Brand: " +brand+ ", Model: " +model+ ", Price per Day: "+price);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String brand = sc.nextLine();
		String model = sc.nextLine();
		double price = sc.nextDouble();
		if(brand.equals("") && (model.equals(""))) {
			System.out.println("Error: Brand and Model cannot be empty");
		}else if(price<=0) {
			System.out.println("Error: Rental Price must be positive");
		}else {
			ZoomCarRentals s = new ZoomCarRentals(brand, model, price);
			s.displayCarInfo();
		}
		sc.close();
		}

	}


