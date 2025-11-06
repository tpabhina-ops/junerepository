package loopstatement;

public class Jumpstatement {
	public static void main (String[] args) {
		//TODO Auto-generatde method stub
		//break
		for(int i=1;i<=10;i++) {
			System.out.println(i);
			if(i==3) {
				break;
			}
		}
		//continue
		for(int j=1;j<=10;j++) {
			if(j==7) {
				continue;
			}
			System.out.println(j);
		}
	}

}
