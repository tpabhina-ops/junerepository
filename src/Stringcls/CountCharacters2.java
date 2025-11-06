package Stringcls;

import java.util.Scanner;

public class CountCharacters2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any string: ");
		//read full line [web:25]
		String s = sc.nextLine();
		
		//includes spaces [web:10]
		int WithSpaces = s.length();
		
		//excludes spaces
		int WithoutSpaces = 0;
		//iterate [web:10]
		for (int i = 0; i < s.length(); i++) {
			//skip spaces [web:38]
			if (s.charAt(i) != ' ')WithoutSpaces++;
			
		}
		System.out.println("With spaces: " + WithSpaces);
		System.out.println("Without spaces: " + WithoutSpaces);
		sc.close();
		
		
		
	}

}
