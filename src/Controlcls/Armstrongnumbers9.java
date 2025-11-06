package Controlcls;

public class Armstrongnumbers9 {
	public static void main(String[] args) {
		System.out.println("Armstrong numbers betweem 1 and 500 are:");
		for (int number = 1; number <= 500; number++) {
			int originalnumber, remainder,result = 0;
			originalnumber = number;
			
			while (originalnumber !=0) {
				remainder = originalnumber % 10;
				result += Math.pow(remainder,3);
				originalnumber /= 10;
			}
			if (result == number) {
				System.out.println(number);
			}
		}
	}

}
