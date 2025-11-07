package Oops;
class V_vehicle{
	String company;

	public void milage() {
		System.out.println("Milage must be above 20 ");
	}
	
}
class C_car extends V_vehicle{
	int seat;
	String color;
	String airbag;
	public void Performance() {
		System.out.println("excellent performance");
	}
	
	
}
class Tyre extends C_car{
	String brand;
	public void quality() {
		System.out.println("quality is good");
	}
	
}

public class MultiTask1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Tyre obj=new Tyre();
		System.out.println("company name ="+(obj.company="Hyundai"));
		System.out.println(" seat number ="+(obj.seat=5));
		System.out.println("airbag is "+(obj.company="available"));
		System.out.println("Brand name ="+(obj.brand="MRF"));
		obj.milage();
		obj.Performance();
		obj.quality();




	}

}
