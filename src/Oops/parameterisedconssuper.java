package Oops;
class CC_parentvehicle{
	public CC_parentvehicle() {
		System.out.println("key start");
	}
	public  CC_parentvehicle(String start) {
		System.out.println(start);
		
	}
}
class B_childvehicle extends CC_parentvehicle{
	public B_childvehicle() {
		super("key start in vehicle");
		System.out.println("kick Start");
		
		
	}
	
}

public class parameterisedconssuper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub 
		B_childvehicle ob=new B_childvehicle();
		
		

	}

}
