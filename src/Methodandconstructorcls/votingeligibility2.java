package Methodandconstructorcls;

public class votingeligibility2 {
	//method to check if a person is eligible to vote
	public static boolean iseligibletovote(int age) {
		if (age >= 18) {
			return true;
		} else {
			return false;
			
		}
	}
	//main method to demonstrate the functionality
	public static void main(String[] args) {
		//Example usage
		int person1age = 20;
		int person2age = 15;
		System.out.println ("Is a person with age " + person1age + "eligible to vote? " + iseligibletovote(person1age));
		System.out.println ("Is a person with age " + person2age + "eligible to vote? " + iseligibletovote(person2age));
	}
}


