package ExceptionThread;

public class Finally {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {2,4,6,8,10};
		int a = 5,b = 0;
		//single try block
		try {
			System.out.println(a/b);
			System.out.println(arr[7]);
		}
		//multiple catch blocks
		catch (ArithmeticException e1) {
			System.out.println("Exception type :"+e1);
		}
		catch(StringIndexOutOfBoundsException e2) {
			System.out.println("Exception type :"+e2);
		}
		catch(Exception e) {
			System.out.println("Exception type :"+e);
		}
		finally {
			for (int i =0;i<arr.length;i++) {
				System.out.println(arr[i]);
			}
			
			
		}
	}


}
