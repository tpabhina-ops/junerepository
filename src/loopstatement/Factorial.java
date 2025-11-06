package loopstatement;

public class Factorial {
	public static void main(String[] args) {
		//TODO Auto-generated method stub
		int fact = 1;
		int n =5;
		for(int i=1;i<n;i++) {
			fact*=i;
		}
		System.out.println("Factorial of 5 is(5!) = "+fact);
	}
}
