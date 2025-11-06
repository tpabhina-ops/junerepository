package Array;

public class MultiDimensional {
	public static void main(String[] args) {
		//TODO Auto-generated method stub
		int arr[][] = new int[3][3]; //declaration
		//initialization
		arr[0][0] = 10;
		arr[0][1] = 20;
		arr[0][2] = 30;
		
		arr[1][0] = 40;
		arr[1][1] = 50;
		arr[1][2] = 60;
		
		arr[2][0] = 70;
		arr[2][1] = 80;
		arr[2][2] =90;
		
		//random access
		System.out.println("value = "+arr[2][0]);
		//sequential access
		for(int i =0; i<3;i++) {//i = row
			for(int j = 0;j<3; j++) {//j = column
				System.out.println(arr[i][j]+" ");
			}
			System.out.println();
		}
		//declaration with initialization
		
		int b[][] = {{1,2,3},{4,5,6}}; //2row 3columns
		//random access
		System.out.println(b[1][1]);
		//sequential access
		for(int i=0;i<2;i++) {
			for (int j=0;j<3;j++) {
				System.out.println(b[i][j]+" ");
			}
			System.out.println();
		
		
				
			
		}
		
	}

}
