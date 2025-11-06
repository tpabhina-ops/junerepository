package Operators;

public class Logicaloperators {
   public static void main(String [] args) {
	   //TODO Auto-generated method stub
	   int a =50, b = 70;
	   boolean val=a>b;
	   boolean val1=a!=b;
	   System.out.println(val+"\n"+val1);
	   System.out.println(!val1); //Logical NOT
	   
	   boolean a1=val&&val1; //Logical AND
	   System.out.println(a1);
	   
	   boolean a2=val||val1;
	   System.out.println(a2);//Logical OR
	   
   }
}
