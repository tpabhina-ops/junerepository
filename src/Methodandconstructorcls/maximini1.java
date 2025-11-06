package Methodandconstructorcls;

import java.util.Scanner;

public class maximini1 {
	public static void printmaximum(int a,int b,int c) {
		int max = a;
		if (b > max) {
			max = b;
		}
		if (c >max) {
			max = c;
		}
			System.out.println("maximum = " + max);
		}
	
		public static void printminimum(int a, int b, int c) {
			int min = a;
			if (b < min) {
				min = b;
			}
			if (c< min) {
				min = c;
		}
			System.out.println("minimum = " + min);
	}
		public static void main(String[] args) {
			Scanner in = new Scanner(System.in);
			
			System.out.print("Enter first number: ");
			int num1 = in.nextInt();
			
			System.out.print("Enter second number: ");
			int num2 = in.nextInt();
			
			System.out.print("Enter third number: ");
			int num3 = in.nextInt();
			
			printmaximum(num1,num2,num3);
			printminimum(num1,num2,num3);
			
			in.close();
		}

		}
