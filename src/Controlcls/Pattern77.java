package Controlcls;

public class Pattern77 {
	public static void main(String[] args) {
		for (int i = 1; i<= 3; i++) {//3 rows
			for (int j = 1; j <= 7; j++) { //7 stars in each row
				System.out.print("*");
				
			}
			System.out.println();
			
		}
		for (int i = 1; i<= 5; i++) {//5 rows
			for (int j = 1; j <= i; j++) { //print stars in equal
				System.out.print("*");
				
			}
			System.out.println();
		}
		int n =5; //number of rows
		for (int i = 1; i<= n; i++) {
			for (int j = 1; j <= i; j++) { 
				System.out.print(" ");//print spaces
				
			}
			for(int k = 1; k <= i; k++) {
				System.out.print("*");	
			}
			System.out.println(); 
		}
	}
}
		



	
		
		   
		  
			