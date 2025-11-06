package MethodAndConstructors;

public class parameterizedConstructor {
	float area;
	public parameterizedConstructor(int length,int breadth) {// parameter passed
		area = length*breadth;
		System.out.println("Area = "+area);
	}
	public static void main(String[] args) {
		//TODO Auto-generated method stub
		parameterizedConstructor obj = new parameterizedConstructor(3,16);
	}
	

}
