package MethodAndConstructors;

public class OddorEven {
	//function with return type and no parameter
	public String oddEven() {
		int num = 10;
		String exp = (num%2==0)?"even":"odd";
		return exp; // here return type is must because we declare return type
	}
	public static void main(String[] args) {
		//TODO Auto-generated method stub
		OddorEven obj = new OddorEven();
		System.out.println("Answer = "+(obj.oddEven()));
		
		//or
		
		String newexp = obj.oddEven();
		System.out.println(newexp);
	}

}
