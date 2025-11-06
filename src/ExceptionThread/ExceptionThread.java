package ExceptionThread;

public class ExceptionThread {
	class myThread extends Thread{//to create a thread use - extends Thread
		public void run() {
			for(int i =1;i<=5; i++) {
				System.out.println("My Thread");
				
			}
		}
	}
	public class Thread_2{
		public static void main(String[] args) {
			//TODO Auto-generated method stub
			
			MyThread ob = new MyThread(); //MyThread is a child class BA, it extents thread class
			ob.Start();
			for(int i = 1;i<5;i++) {
				System.out.println("Main Thread in program");	
			}
			
		}
	}

}
