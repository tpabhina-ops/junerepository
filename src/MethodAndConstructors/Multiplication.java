package MethodAndConstructors;

public class Multiplication {
	//function with no return type and with parameter
	public void mulTable(int num) {
		for (int i = 1;i<=10;i++) {
			System.out.println(i+"*"+num+"="+(num*i));
		}
	}
	public static void main(String[] args) {
		//TODO Auto-generated method stub
		Multiplication obj = new Multiplication();
		obj.mulTable(3);
	}

}
