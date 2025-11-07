package Oops;

public class Birdshow implements parent_birdsInterface{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		parent_birdsInterface ob=new Birdshow();
		ob.display();
		ob.sound();
		

	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("birds");
		
	}

	@Override
	public void sound() {
		// TODO Auto-generated method stub
		System.out.println("Tweet...Tweet");
	}

}
