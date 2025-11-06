package basic1;

public class NumberComparison7 {
	public static void main(String[] args) {
		//Define the two numbers
		int f_n = 25;
		int s_n = 39;
		
		System.out.println("Comparing number: f_n = " + f_n + " ,s_n = " + s_n);
		
		//check expression 1: 25 != 39
		System.out.println("1.Is" + f_n + " != " + s_n + " ? " + (f_n != s_n));
		
		//check expression 2: 25 < 39
		System.out.println("2. Is " + f_n + " < " + s_n + " ? " + (f_n > s_n));
		
		//check expression3: 25 >= 39
		System.out.println("3.Is" + f_n + " >= " +s_n + " ? " + (f_n >= s_n) );
		
	
	}

}
