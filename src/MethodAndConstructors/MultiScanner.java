package MethodAndConstructors;
import java.util.Scanner;
public class MultiScanner {
	//function with no return type and with parameter
	public void mulTable(int num) {
		for (int i = 1; i <=10; i++) {
			System.out.println(i + " * " + num + " = " + (num * i));
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); // create scanner object
		System.out.print("Enter a number: ");
		int number = sc.nextInt();// take input
		MultiScanner obj = new MultiScanner();
		obj.mulTable(number);//pass user input to method
		sc.close(); // close scanner
		
	}
	

}
