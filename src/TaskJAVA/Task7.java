package TaskJAVA;
class Animal{
	public void sound() {
	System.out.println("tweet......tweet");
		
	}
}
class lion extends Animal{
	public void sound() {
		System.out.println("roars....roars");
	}
}
class Tiger extends Animal{
	public void sound() {
		System.out.println("growls.....growls");
	}
} 


public class Task7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		lion ob=new lion();
		Tiger obj=new Tiger();
		obj.sound();
		ob.sound();

	}

}
