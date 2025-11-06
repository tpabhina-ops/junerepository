package Arrayclss;

public class ReverseArray {
	//method to reverse an array using the two-pointer technique
	static void reverseArray(int arr[], int start, int end) {
		while (start < end) {
			//store the element at 'start'in a temporary variable
			int temp = arr[start];
			//Replace the element at 'start' with the element at 'end'
			arr[start] = arr[end];
			//Replace the element at 'end' with the stored temporary value
			arr[end] = temp;
			//move the'start' point one step to the right
			start++;
			//move the 'end' pointer one step to the left
			end--;
			
		}
	}

    //method to print the elements of an array
	static void printArray(int arr[]) {
		for (int i = 0; i < arr.length; i++) {
			
			System.out.print(arr[i] + " ");
			
		}
		//new line for better formatting
		System.out.println();
	}
		public static void main(String[] args) {
			int arr[] = {1,2,3,4,5,6};//example array
			System.out.print("orginal Array: ");
			printArray(arr);//print original array
			reverseArray(arr,0,arr.length - 1);//call the reverse method
			System.out.print("Reversed Array: ");
			printArray(arr);//print reversed array
		
	
			
		}
	}
