package Arrayclss;

public class MaxminArray2 {
	public static void main(String[] args) {
		int[] arr = {10,5,20,8,15,2};//Example array
		int max = arr[0]; //Initialize max with the first element
		int min = arr[0]; //Initialize min with the first element
		
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i]; //update max if a larger element is found
				
			}
			if (arr[i] < min) {
				min = arr[i]; //update min if a smaller element is found
				
			}
		}
		System.out.println("Maximum value in the array: " + max);
		System.out.println("Minimum value in the array: " + min);
		
		
		
	}

}
