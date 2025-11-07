package ExceptionThreadpkg;
class Newthread implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getName());
		
	}
	
	}
	


public class ImplementRunnable {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		for(int i=0;i<5;i++) {
			Newthread ob=new Newthread();
			Thread ob1=new Thread(ob);
			ob1.start();
			ob1.sleep(1000);
			
		}

	}

}
