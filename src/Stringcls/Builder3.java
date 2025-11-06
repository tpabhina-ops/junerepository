package Stringcls;

public class Builder3 {
	public static void main(String[] args, StringBuilder StringBuilder) {
		String originalString = "Hello World!";
		
		//create a StringBuilder object with the original string
		StringBuilder = new StringBuilder(originalString);
		
		
		//use the reverse() method of StringBuilder
		StringBuilder.reverse();
		
		//Convert the reversed StringBuilder back to a String
		String reversedString = StringBuilder.toString();
		
		
		System.out.println("original string: " + originalString);
		System.out.println("Reversed string: " + reversedString);
		}
	}


