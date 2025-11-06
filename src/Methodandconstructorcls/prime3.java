package Methodandconstructorcls;

public class prime3 {
public static boolean isprime(int number) {
	// prime number are natural numbers grater than1.
	// a number less than or equal to 1 is not a prime number.
	if (number <= 1) {
		return false;
	}
	//2 is the only even prime number.
	if (number == 2) {
		return true;
	}
	//all other even numbers are not prime numbers.
	if (number % 2 == 0) {
		return false;
	}
	// check for odd divisors from 3 up to the square root of the number.
	// if a number has a divisor, it must have one less than or equal to its square root.
	for (int i = 3; i * i <= number; i +=2) {
		if (number % i == 0) {
			return false;
		}
	}

// if no divisor are found,the number is prime.
return true;
}

public static void main (String[] args) {
	int testnumber = 29;
	if (isprime(testnumber)) {
		System.out.println(testnumber + " is a prime number.");
	}else {
		System.out.println(testnumber + " is not a prime number.");	
	 }
   }
}
	
	

