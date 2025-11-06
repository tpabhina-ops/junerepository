package MethodAndConstructors;

public class CopyConstructor {
	float area;
	public CopyConstructor(int length ,int breadth) { //parameter passed
		area = length*breadth;
	}
	public void display() {
		System.out.println("Area = "+area);
	}
	public static void main(String[] args) {
		//TODO Auto-generated method stub
		CopyConstructor obj = new CopyConstructor(3,16);
		obj.display();
		//copy constructor
		//copy constructor
		CopyConstructor obj1 = obj;
		obj1.display();
	}

}
