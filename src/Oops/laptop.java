package Oops;
class laptops{
	String proccessor;
	public void color() {
		System.out.println("colour is different for each");
	}
}
	
	class Gaminglaptop extends laptops{
		String RAM;
		public void graphicscard() {
			System.out.println("6GB – 8GB GDDR6");
		}
	}


public class laptop {
	public static void main(String args[]) {
		//company obj=new company();
		Gaminglaptop obj1=new Gaminglaptop();
		
		System.out.println("proccessor="+(obj1.proccessor="intel core i3"));
		//System.out.println("company name="+(obj.companyname=" asus"));
		System.out.println("RAM="+(obj1.RAM ="4GB"));
		obj1.graphicscard();
		//obj1.price();
		obj1.color();
		
	}
	
	

}
