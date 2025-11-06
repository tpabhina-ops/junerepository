package oppscls;

public class Member1 {
	// Base class Member
	class Member {
	    String name;
	    int age;
	    String phoneNumber;
	    String address;
	    double salary;

	    void printSalary() {
	        System.out.println("Salary: " + salary);
	    }
	}

	// Employee class inheriting Member
	class Employee extends Member {
	    String specialization;
	}

	// Manager class inheriting Member
	class Manager extends Member {
	    String department;
	}

	public class Main {
	    public static void main(String[] args) {
	        // Create Employee object
	        Employee emp = new Employee();
	        emp.name = "John";
	        emp.age = 28;
	        emp.phoneNumber = "9876543210";
	        emp.address = "123 Main St";
	        emp.salary = 55000;
	        emp.specialization = "Software Development";

	        // Print Employee details
	        System.out.println("Employee Details:");
	        System.out.println("Name: " + emp.name);
	        System.out.println("Age: " + emp.age);
	        System.out.println("Phone Number: " + emp.phoneNumber);
	        System.out.println("Address: " + emp.address);
	        emp.printSalary();
	        System.out.println("Specialization: " + emp.specialization);

	        System.out.println();

	        // Create Manager object
	        Manager mgr = new Manager();
	        mgr.name = "Alice";
	        mgr.age = 35;
	        
	        
	        
	        mgr.phoneNumber = "9123456780";
	        mgr.address = "456 Market St";
	        mgr.salary = 80000;
	        mgr.department = "IT";

	        // Print Manager details
	        System.out.println("Manager Details:");
	        System.out.println("Name: " + mgr.name);
	        System.out.println("Age: " + mgr.age);
	        System.out.println("Phone Number: " + mgr.phoneNumber);
	        
	        
	        
	        System.out.println("Address: " + mgr.address);
	        mgr.printSalary();
	        System.out.println("Department: " + mgr.department);
	    }
	}



