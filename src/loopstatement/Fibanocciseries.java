package loopstatement;
 import java.util.Scanner;

public class Fibanocciseries {
	public static void main (String[] args) {
		Scanner fib = new Scanner(System.in);
		// take input from user
		System.out.print("Enter the number to find fibonacci series:");
		int n = fib.nextInt();
		int first = 0, second = 1;
		System.out.println("Fibonacci Series up to" + n);
		for (int i = 1;i <=n;i++) {
			System.out.print(first +" ");
			int next = first + second;
			first = second;
			second = next;
		}
		fib.close();
	}

}
