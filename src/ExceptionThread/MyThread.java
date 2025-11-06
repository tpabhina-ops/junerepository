package ExceptionThread;

public class MyThread { // to create a thread use - extends Thread
	public void run() {
		for(int i =1; i<=5; i++) {
			System.out.println("My Thread");
		}
	}

}
public class Thread_2 {
	//TODO Auto-generated method stub
	
	MyThread ob = new MyThread(); // My Thread is a child class ba,it erxtends thread class
	ob.Start();
	
	for(int i = 1; i<5;i++) {
		System.out.println("Main Thread in program");
	}
	
 }

}
