package basic1;

public class Sumoftwo9 {
	public static boolean areSumEqual(int num1,int num2,int num3) {
		return num1+ num2==num3;
		
	}
	public static void main(String[] args) {
		//example 1 : sum of 5 and 10 is 15, which equals the third number.
		int number1 = 5;
		int number2 = 10;
		int number3 = 15;
		System.out.println(" Input the firstnumber: " + number1);
		System.out.println(" Input the second number: " + number2);
		System.out.println(" Input the thirdtnumber: " + number3);
		System.out.println(" The result is: " + areSumEqual(number1,number2,number3));//Expected: true
		
		System.out.println("---");
		//Example 2: sum of 2 and 3 is 5,which does not equal the third number 4.
		int a = 2;
		int b =3;
		int c = 4;
		System.out.println(" Input the firstnumber: " + a);
		System.out.println(" Input the second number: " + b);
		System.out.println(" Input the thirdtnumber: " + c);
		System.out.println(" The result is: " + areSumEqual(a ,b ,c));//Expected: false
		
	}

}
