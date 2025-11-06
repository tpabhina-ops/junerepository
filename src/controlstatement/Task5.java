package controlstatement;

public class Task5 {
	public static void main(String[] args) {
		int mark=68;
		if(mark>90) {
			System.out.println("Grade A");
		}
		else if (mark>=70 && mark<89) {
			System.out.println("Grade B");
		}
		else if (mark>50 && mark<69) {
			System.out.println("Grade C");
		}
		else if (mark<50) {
			System.out.println("Grade D");
		}
	}

}
