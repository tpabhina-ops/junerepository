package MethodAndConstructors;

public class RectConstructor {
	//instance variable
	int length,breadth;
	float area;
	
	//Default constructor() {
	public RectConstructor() {
		length = 10;
		breadth = 5;
		area = length*breadth;
		System.out.println("Area of Rectangle ="+area);
	}
	public static void main(String[] args) {
		RectConstructor rect = new RectConstructor();//RectConstructor() - constructor
		
	}

}
