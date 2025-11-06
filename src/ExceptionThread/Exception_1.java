package ExceptionThread;

public class Exception_1 {
	public static void main(String[] args) {
		//TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5,6};
		try {//contains code that may exception
			System.out.println(arr[7]);
		}
		catch(Exception e) {//displays what type of exception is
			System.out.println("Type of exception :"+e);
		}
		for (int i =0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
	}

}
