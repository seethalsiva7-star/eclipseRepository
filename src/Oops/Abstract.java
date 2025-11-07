package Oops;
abstract class P_vehicle{
	abstract public void start();
	public void speed() {
		System.out.println("120");
	}
		
	}
class C_bike extends  P_vehicle{

	@Override
	public void start() {
		// TODO Auto-generated method stub
		System.out.println("kick start");
		
	}
	
}
class C_cars extends P_vehicle{

	@Override
	public void start() {
		// TODO Auto-generated method stub
		System.out.println("self start");
		
		
	}
	
}
public class Abstract {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C_cars ob=new C_cars();
		ob.start();
		ob.speed();
		
		

	}

}
