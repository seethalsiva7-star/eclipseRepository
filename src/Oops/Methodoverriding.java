package Oops;
class B_bird{
	public void sound() {
		System.out.println("tweeet........tweet");
	}
}
class D_duck extends B_bird{
	public void sound() {
		System.out.println("Quack...........Quack");
	  
	}
}

public class Methodoverriding {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		D_duck ob =new D_duck();
		//B_bird dp=new D_duck();--this is called Dynamic binding
		//dp.sound();
		ob.sound();
		

	}

}
