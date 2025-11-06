package oppscls;

public class samandjohn10 {
	    int rollNo;
	    String name;
	    String phoneNumber;
	    String address;

	    // Constructor to initialize the student object
	    public samandjohn10 (int rollNo, String name, String phoneNumber, String address) {
	        this.rollNo = rollNo;
	        this.name = name;
	        this.phoneNumber = phoneNumber;
	        this.address = address;
	    }
	}

	 class Solution {
	    public static void main(String[] args) {
	        // Create two Student objects
	        Student student1 = new student(101, "Sam", "123-456-7890", "123 Main Street, Anytown");
	        Student student2 = new student(102, "John", "987-654-3210", "456 Oak Avenue, Otherville");

	        // Print the details of the two students
	        System.out.println("Student 1 Details:");
	        System.out.println("Roll Number: " + student1.rollNo);
	        System.out.println("Name: " + student1.name);
	        System.out.println("Phone Number: " + student1.phoneNumber);
	        System.out.println("Address: " + student1.address);
	        System.out.println();

	        System.out.println("Student 2 Details:");
	        System.out.println("Roll Number: " + student2.rollNo);
	        System.out.println("Name: " + student2.name);
	        System.out.println("Phone Number: " + student2.phoneNumber);
	        System.out.println("Address: " + student2.address);
	    }
	}




