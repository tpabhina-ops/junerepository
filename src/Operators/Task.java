package Operators;

public class Task {
	public static void main(String[] args) {
		//TODO Auto-generated method stub
		int A =20;
		//Increment
		int x = A++; //postfix
		System.out.println(x);
		System.out.println(A);
		
		int y = ++A; //prefix
		System.out.println(A);
		System.out.println(y);
		
		//Decrement
		int z =A--; //postfix
		System.out.println(z);
		System.out.println(A);
		
		int b = --A; //prefix
		System.out.println(b);
		System.out.println(A);
		
	}
}
