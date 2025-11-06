package MethodAndConstructors;
import java.util.Scanner;

public class AreaScanner {
	public void areaofcircle() {
		//function with no parameter and no return type
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the radius of the circle: ");
		int radius = sc.nextInt();
		
		double area = 3.14 * (radius^2); //we can use r*r instead of ^2
		System.out.println("Area of circle = " + area);
		sc.close();
		
	}
	public static void main(String[] args) {
		AreaScanner obj = new AreaScanner();
		obj.areaofcircle();
	}

}
