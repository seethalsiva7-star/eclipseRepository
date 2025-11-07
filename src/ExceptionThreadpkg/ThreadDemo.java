package ExceptionThreadpkg;

public class ThreadDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread t=Thread.currentThread();
		System.out.println(t);
		
		String currentThreadName=Thread.currentThread().getName();
		System.out.println(currentThreadName);
		t.setName(currentThreadName);
		System.out.println(t);
		int currentThread=Thread.currentThread().getPriority();
		System.out.println(currentThreadName);
		t.setPriority(currentThread);
		System.out.println(t);
		
		
		t.setName("My thread");
		System.out.println(t);
		try {
			for(int i=5;i>0;i--) {
				System.out.println(i);
				Thread.sleep(1000);//may get exception so give try or catch
			}
		}
		catch(Exception e) {
			System.out.println(e);
			
		}


	}

}
