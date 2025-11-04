package com.codegnan.oopexamples;

import java.util.Scanner;

public class BrightFutureAcademy {
		    int id;
		    String name;
		    String status;

		    // Constructor
		    BrightFutureAcademy(int id, String name, String status) {
		        this.id = id;
		       this.name = name;
		        this.status = status;
		    }

		    // Method to display attendance details
		    void displayAttendance() {
		        System.out.println("ID: " + id + ", Name: " + name + ", Status: " + status);
		    }

		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        int id = sc.nextInt();
		        sc.nextLine();  // to consume newline
		        String name = sc.nextLine();
		        String status = sc.nextLine();

		        if (id <= 0) {
		            System.out.println("Error: ID must be positive");
		        } else if (name.equals("")) {
		            System.out.println("Error: Name cannot be empty");
		        } else if (!(status.equals("Present") || status.equals("Absent"))) {
		            System.out.println("Error: Status must be \"Present\" or \"Absent\"");
		        } else {
		            BrightFutureAcademy s = new BrightFutureAcademy(id, name, status);
		            s.displayAttendance();
		        }

		        sc.close();
		    }
		}

	


