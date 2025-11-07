package ExceptionThreadpkg;
class Mythread extends Thread{
	public void run() {
		for(int i=1;i<5;i++) {
			System.out.println("My thread");
		}
	}
}

public class threadpro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mythread ob=new Mythread();
		ob.start();
		for(int i=1;i<5;i++) {
			System.out.println("Main thread");
			
		}

	}

}
