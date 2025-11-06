package MethodAndConstructors;

public class Staticinstancemethod {
	//static method
	public static void display() {
		System.out.println("Hello world");
	}
	//instance method
	public void print() {
		System.out.println("Hai...");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		display();//direct call no need to create object
		Staticinstancemethod obj = new Staticinstancemethod(); //want to create object
		obj.print();
		
				
	}

}
