package loopstatement;

public class Task5 {
	public static void main(String[] args) {
		//TODO Auto -generated method stub
		int n = 1;
		for(int i=5;i>=n;i--) {//reverse order
			for (int j=1;j<i;j++) {
				System.out.print(""+i);
			}
			System.out.println();
			
		}
		for(int i=5;i>n;i--) { //reverse order
			for(int j=1;j<i;j++) {
				System.out.print(" "+i);
			}
			System.out.println();
		}
	}

}
