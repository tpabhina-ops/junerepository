package Operators;

public class Relationaloperators {
	public static void main(String args[]) {
		int a=10,b=20,c=30;
		boolean r1=a>b;
		boolean r2=b>=a;
		System.out.println(r1+"\n"+r2);
		
		boolean r3=b>c;
		boolean r4=c<=a;
		System.out.println(r3+"\n"+r4);
		boolean r5=a==c;
		boolean r6=a!=b;
		System.out.println(r6+"\n"+r5);
	}
}
