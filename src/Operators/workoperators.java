package Operators;

public class workoperators {
	public static void main(String args[]) {
//  !(a||b)	
		int x=10,y=20;
		boolean a=x>y;//false
		boolean b= x==y;//false
		boolean r1 =(a||b) ;//false
		System.out.println(!r1);//true
	
	//	!(a & & b)
		boolean a1=x<y; //true
		boolean b1=x!=y;//true
		boolean r2=(a1&&b1);//true
		System.out.println(!r2);
		
	//!( (a||b)	
		
		
		
		
	}
}
