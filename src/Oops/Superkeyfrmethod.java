package Oops;
//method overriding
class p_parent{
	public void start() {
		System.out.println("key start");
		
	}
}
class C_childbike extends p_parent {
	public void start() {
		super.start();
		System.out.println("kick start");
	}
}

public class Superkeyfrmethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C_childbike ob=new C_childbike();
		ob.start();
		

	}

}
