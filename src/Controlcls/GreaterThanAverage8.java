package Controlcls;

import java.util.Arrays;

public class GreaterThanAverage8 {
	public static void main(String[] args) {
		int[] originalarray = {1,4,17,7,25,3,100};
		double sum = 0;
		for (int num : originalarray) {
			sum += num;
		}
		double average = sum / originalarray.length;
		System.out.println("The originalarray is: " + Arrays. toString(originalarray ));
		System.out.println("The average of the said array is: " + average );
		
		System.out.println("The numbers in the said array that are greater than the average are:" );
		for (int num : originalarray) {
			if (num > average) {
				System.out.println(num);
			}
		
		
		}
	}

}
