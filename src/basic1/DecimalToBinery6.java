package basic1;

import java.util.Scanner;

public class DecimalToBinery6 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a decimal number: ");
		int decimalNumber = input.nextInt();
		input.close();
		
		StringBuilder binaryString = new StringBuilder();
		
		if (decimalNumber ==0) {
			binaryString.append("0");
		}else {
			while (decimalNumber > 0) {
				int remainder = decimalNumber % 2;
				binaryString.insert(0, remainder);//prepend the remainder
				decimalNumber = decimalNumber /2;
			}
		}
		System.out.println("Binary equivalent: " + binaryString.toString());
		
	}

}
