package Array;

public class SingleDimensional {
	public static void main(String[] args) {
		//TODO Auto-generated method stub
		int arr[] = new int [5]; //declaration
		arr[0] = 10;
		arr[1] = 20;
		arr[2] = 30;
		arr[3] = 40;
		arr[4] = 50; //initialization
		System.out.println("value in Index[2] = " +arr[2]);//random access
		for(int i =0;i<5;i++) {
			System.out.println(arr[i]); //sequential access
		}
		//declaration with initialization
		int a[] = {1,2,3,4,5,6};
		System.out.println("value in Index[2] =" +arr[2]); //random access
		for(int i =0;i<6;i++) {
			System.out.println(a[i]);//sequential access
		}
		for (int data : a) { //for each loop
			System.out.println("Datas in a = "+data);
		
		}
	}

}
