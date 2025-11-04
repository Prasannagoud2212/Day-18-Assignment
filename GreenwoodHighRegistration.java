package com.codegnan.oopexamples;

import java.util.Scanner;

public class GreenwoodHighRegistration {
	String name;
	int rollNumber;
	int grade;
	 //constructor
	GreenwoodHighRegistration(String n, int r, int g){
		name = n;
		rollNumber = r;
		grade = g;
	}
	//Method to show student details
	void showProfile() {
		System.out.println("Name: "+name+", RollNumber: "+ rollNumber+", Grade: "+grade);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String name = sc.nextLine();
		int roll=sc.nextInt();
		int grade = sc.nextInt();
		if(name.equals("")) {
			System.out.println("Error: Name cannot be empty");
		}else if(roll <= 0) {
			System.out.println("Error: Roll number positive");
		}else if(grade < 1 || grade > 12) {
			System.out.println("Error: Grade level must be between 1 and 12");
		}else {
			GreenwoodHighRegistration s = new GreenwoodHighRegistration(name, roll, grade);
			s.showProfile();
		}
		sc.close();
		}
	}


