package Oops;
class vehicle{
	String company;
	public void fuel() {
		System.out.println("petrol..");
	}
}
class Car extends vehicle{
	String color="red";
	public void speed() {
		System.out.println("minimum 120");
	}
}
class Bike extends Car{
	int price=500000;
	public void start() {
		System.out.println("key start");
	}
}

public class Hyrarchicalinheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car obj=new Car();
		
		System.out.println("company="+(obj.company="honda"));
		System.out.println("color="+(obj.color));
		obj.fuel();
		obj.speed();
		
		Bike ob=new Bike();
		System.out.println("price="+(ob.price));
		System.out.println("bike color="+(ob.color));
		System.out.println("company="+(ob.company="TVS"));
		ob.start();
		ob.speed();


	}

}
