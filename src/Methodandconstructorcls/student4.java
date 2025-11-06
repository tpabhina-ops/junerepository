package Methodandconstructorcls;

public class student4 {
	int id;
	String name;
	//parameterized constructor
	
	student4(int i, String n){
		id = i;
		name = n;
	}
	//copy constructors
	student4 (student4 s){
		id = s.id;
		name = s.name;
	}
	void display() {
		System.out.println("ID: " + id+ ", Name: " + name);
	}
	public static void main(String[] args) {
		//Create first object
		student4 s1 = new student4(101,"Abhina");
		//create second object by copy values from s1
		student4 s2 = new student4(s1);
		System.out.println("details of first object:");
		s1.display();
		
		System.out.println("details of copied object:");
		s1.display();
	}

}
