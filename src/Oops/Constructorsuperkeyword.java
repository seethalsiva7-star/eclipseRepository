package Oops;
class c_parentvehicle{
	public c_parentvehicle() {
		System.out.println("key start");
	}
	//
}
class CC_childbike extends c_parentvehicle{
	public CC_childbike() {
		System.out.println("Kick start");
		
	}
}

public class Constructorsuperkeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CC_childbike ob= new CC_childbike();
		

	}

}
