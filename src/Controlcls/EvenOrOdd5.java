package Controlcls;

import java.util.Scanner;

public class EvenOrOdd5 {
	public static void main(String[] args) {
		
		// create a Scanner object to read input 
		Scanner Scanner = new Scanner (System.in);
		
		//prompt the user to input a number
		System.out.print("Input a number: ");
		
		// read the integer from the user
		int number = Scanner .nextInt();
		// check if the number is even or odd using the modulo operator
		// An even number has a reminder of 0 when divided by 2
		if (number % 2 == 0) {
			System.out.println(1);
		} else {
			System.out.println(0);
		}
		
		//close the scanner
		Scanner .close();
	}

}
