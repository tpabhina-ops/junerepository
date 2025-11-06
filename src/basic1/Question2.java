package basic1;

import java.util.Scanner;

public class Question2 {
	public static void main(String[] args) {
		//create scanner object
		Scanner sc = new Scanner (System.in);
		//Read first float
		System.out.print("Enter first number:");
		
		float num1 = sc.nextFloat();
		//Read second float
		
		System.out.print("Enter second number: ");
		float num2 = sc.nextFloat();
		//multiply
		float product = num1 * num2;
		System.out.println("The product is: " + product);
		
		
	}

}
