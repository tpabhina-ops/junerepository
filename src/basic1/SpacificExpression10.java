package basic1;

public class SpacificExpression10 {
	public static void main(String[] args) {
		//a) 101 + 0 / 3
		System.out.println("a) " + (101 + 0 / 3));
		
		//b) 3.0e-6 * 10000000.1
		System.out.println("b) " + ( 3.0e-6 * 10000000.1));
		
		//c) true && true
		System.out.println("c) " + (true && true ));
		
		//d) false && true
		System.out.println("d) " + (false && true ));
		
		//e)false && false // (true && true )
		System.out.println("e) " + ((false && false ) || (true && true )));
		
		//f) (false // false) && (true && true )
		System.out.println("f) " + ((false || false ) && (true && true )));
		
		
		
		
	}

}
