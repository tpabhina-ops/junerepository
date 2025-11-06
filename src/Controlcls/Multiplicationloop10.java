package Controlcls;

public class Multiplicationloop10 {
	public static void main(String[] args) {
		int[] numbers = {24,50,29};
		for (int num : numbers) {
			System.out.println("Multiplication table of " + num + ":");
			int i = 1;
			do {
				System.out.println(num + " * " + i + " = " + (num * i));
				i++;
				
			}while (i <= 10);
			System.out.println();
			
		}
	}

}
