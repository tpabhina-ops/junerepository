package Arrayclss;

public class CalculateAverageArray3 {
	public static void main(String[] args) {
		// Declare and initialize an array of integers
		int[] numbers = {10,20,30,40,50};
		
		//Initialize a variable to store the sum of array elements
		double sum = 0; // use double to handle potential decimal average
		
		//Calculate the sum of all elements in the array
		for (int number : numbers) {
			sum += number;
			
		}
		//Calculate the average by dividing the sum by the number of elements
		//Cast sum to double to ensure floating- point division
		double average = sum / numbers.length;
		
		//Print the calculated average
		System.out.println("The average value of array elements is: " + average);
		
	}

}
