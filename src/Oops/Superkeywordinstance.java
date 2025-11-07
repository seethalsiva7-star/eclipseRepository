package Oops;
//method overriding
class  parentvehicle{
	int speed=120;
}
class childbike extends parentvehicle {
	int speed=60;

public void display() {
	System.out.println(super.speed);
	System.out.println(speed);
}}

public class Superkeywordinstance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		childbike ob=new childbike();
		ob.display();

	}

}
