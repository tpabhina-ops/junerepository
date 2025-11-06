package Controlcls;

import java.util.Scanner;

public class CompareTwoNumber3 {
	public static void main(String[] args) {
		//create a scanner object to read user input
		Scanner scanner = new Scanner(System.in);
		
	 //prompt the user for the first integer
		System.out.print("Input first integer: ");
		int num1 = scanner .nextInt();
		//prompt the user for the second integer
		System.out.print("Input second integer: ");
		int num2 = scanner.nextInt();
		//close the scanner
		scanner.close();
		//print the comparison results
		System.out.println("Expected output");
		//compare using the not equal to operator
		if (num1 < num2) {
			System.out.println(num1 + " < " + num2);
			
		}
		//compare using the less than or equal to operator
		if (num1 <= num2) {
			System.out.println(num1 + " <= " + num2);
		}
	}

}
