package Operators;

public class unaryoperators {
	public static void main (String args[])
	{
		//unary minus(-)
		int num =3;
		System.out.println(-num);
		
		// not operator
		boolean count =true;
		System.out.println(!count);//(!true)
		
		//increment operator
		int j=16;
		j++;//j=j+1 i.e j=16+1=17 post- increment
		System.out.println(j);
		
		int k=96; //pre-increment
		++k; //k=k+1=97
		System.out.println(k);
		
		//decrement operator
		int a=23;
		a--; //post-decrement
		System.out.println(a);
		
		int R=98;
		--R; //pre-decrement
		System.out.println(R);
		
		//bitwise complement
		int y=8;
		System.out.println(~y);// -(x+1)
	}
}
