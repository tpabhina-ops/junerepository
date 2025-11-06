package ExceptionThread;

public class Thread_1 {
	public static void main(String[] args) {
		//TODO Auto-generated method stub
		Thread t = Thread.currentThread(); //get current thread in the[rogram
		System.out.println("Current thread :" +t);
		
		String CurrentThreadName = Thread.currentThread().getName(); //get the name of the current thread
		System.out.println("CurrentThreadName :"+CurrentThreadName);
		
		int priority = Thread.currentThread().getPriority(); //get the priority of thread
		System.out.println("Priority : "+priority);
		
		t.setName("My Thread"); //set a name for thread
		System.out.println(t);
		try {
			for(int i = 0;i<=5;i++) {
				System.out.println(i);	
				Thread.sleep(1500);
			}
		}
		catch(Exception e) {
			System.out.println("Exception : "+e);	
		}
		
	}

}
