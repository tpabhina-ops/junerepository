package MethodAndConstructors;

public class Userdefinedmethod {
	public void add() {
		int num1,num2,sum;
		num1 = 10;
		num2 = 20;
		sum =num1+num2;
		System.out.println("sum is = "+sum);
	}
	public static void main(String[] args) {
		Userdefinemethod obj = new Userdefinemethod();
		obj.add();
	}

}
