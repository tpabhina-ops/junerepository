package basic1;

import java.util.Scanner;

public class EvenTernaryOperator8 {
	public static void main(String[] args) {
		//create a scanner object to read user input
		Scanner input = new Scanner(System.in);
		
		//prompt the user to enter a number
		System.out.print(" Enter a number: ");
		
		// Read the integer from the user
		int number = input. nextInt();
		
		//Close the Scanner
		input.close();
		
		//use the ternary operator to determine if the number is even or odd
		//and store the result in a string variable
		String result = (number % 2 == 0 )? " The number is even." : "The number is odd.";
		
		//print the result
		System.out.println(result);
	}

}
