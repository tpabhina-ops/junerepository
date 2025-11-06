package Stringcls;

import java.util.Scanner;

public class FullLine5 {
	public static void main(String[] args) {
		//create scanner [web:4]
		Scanner sc = new Scanner(System.in);
		//prompt [web:32]
		System.out.print("Enter any string: ");
		//read full line [web:25]
		String text = sc.nextLine();
		//print input [web:4]
		System.out.println(text);
		sc.close();
		
	}

}
