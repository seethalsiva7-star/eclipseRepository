package Oops;
class Parentbird{
	public void haslegs() {
		System.out.println("2 legs");
	}
	public void haslegs(int nooflegs) {
		System.out.println("number of leg="+nooflegs);
		
	}public void sound() {
		System.out.println("tweet........tweet");
	}
}
class crow extends Parentbird{
	public void sound() {
		System.out.println("kakkaa.......kakkaa");
	}
	
}

public class Methodoverloadingandoverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		crow ob=new crow();
		ob.haslegs(4);
		ob.sound();
		ob.haslegs();

	}

}
