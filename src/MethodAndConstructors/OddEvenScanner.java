package MethodAndConstructors;
import java.util.Scanner;

public class OddEvenScanner {
	//function with return type and no parameter
	public String oddEven(Scanner sc) {
		System.out.print("Enter a number: ");
		int num = sc.nextInt(); // take input from user
		return (num % 2 == 0) ? "even" : "odd"; //return result
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); // create scanner once
		OddEvenScanner obj = new OddEvenScanner();
		//directly printing returned value
		System.out.println("Answer = " + obj.oddEven(sc));
		
		//or storing in a variable
		//String newexp = obj.oddEven(sc);
		//System.out.println("Result = " + newexp);
		
		sc.close(); // close at the end
		
		
	}

}
