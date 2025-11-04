package com.codegnan.oopexamples;
     class student{
	//Instance Variables
			String name;
			int rollNumber;
			int[] marks = new int[3];
			
			//Default Constructor
			student() {
				name= "unknown";
				rollNumber = 0;
				marks[0]=0;
				marks[1]=0;
				marks[2]=0;
			}
			
			//Parameterized Constructor
			public student(String name, int rollNumber, int[] marks) {
				this.name = name;
				this.rollNumber = rollNumber;
				this.marks = marks;
			}
			
			//Method to dispaly details
			void displayDetails() {
				System.out.println("Name: "+name);
				System.out.println("RollNumber: "+rollNumber);
				System.out.println("Marks: "+marks[0] +", "+marks[1]+", "+marks[2]);
			} 
			
			//method to calculate the total marks
			int calculateTotal() {
				int total =marks[0]+marks[1]+marks[2];
				return total;
			}
			
			//method to calculate average marks
			double calculateAverage() {
				double average = calculateTotal()/3.0;
				return average;
			}
		}

		//student demo class	
      public class StudentInfo {
    	  public static void main(String[] args) {
    	//object using default constructor
			student s1 = new student();
			System.out.println("default constructor StudentInfo");
			s1.displayDetails();
			System.out.println("Total Marks: " + s1.calculateTotal());
			System.out.println("Average Marks: "+s1.calculateAverage());
			System.out.println();
			
			//object creation using parameterized constrcutor
			int[] marks = {85,76,90};
			student s2 = new student("Arha", 102, marks);
			System.out.println("Parameterized constructor StudentInfo");
			s2.displayDetails();
			System.out.println("Total Marks: "+s2.calculateTotal());
			System.out.println("Average Marks: "+s2.calculateAverage());
    	  }
      }
	