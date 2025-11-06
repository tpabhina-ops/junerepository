package Array;
import java.util.Scanner;

public class MultiScanner {
   public static void main(String[] args) {
	   //TODO Auto-generated method stub
	   Scanner scan = new Scanner(System.in);
	   //Taking rows and columns as input
	   System.out.print("Enter number of row: ");
	   int row = scan.nextInt();
	   System.out.print("Enter number of columns: ");
	   int cols = scan.nextInt();
	   //Declare 2D array
	   int[][] arr = new int[row][cols];
	   // Input elements
	   System.out.println("Enter array elements: ");
	   for (int i = 0;i < row;i++) {
		   for (int j = 0;j < cols; j++) {
			   System.out.print("Element at [" + i + "][" + j + "]: ");
			   arr[i][j] = scan.nextInt();
		   }
		   }
	   // print elements
	   System.out.println("\nArray elements are: ");
	   for (int i = 0; i < row; i++) {
		   for (int j = 0;j <cols; j++) {
			   System.out.print(arr[i][j] +" ");
		   }
		   System.out.println();// new line after each row
		   }
	   scan.close();
		   
		   
	   }
   }

