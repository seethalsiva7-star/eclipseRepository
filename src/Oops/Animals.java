package Oops;
class Animal{
	String color ;
	public void eat() {
		System.out.println("animal eating...");
	}
}
class dog extends Animal{
	String breed;
	public void sound() {
		System.out.println("barking...");
	}
}

public class Animals {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		dog obj=new dog();
		System.out.println("breed="+(obj.breed="pug"));
		System.out.println("color="+(obj.color="black"));
		//method call
		obj.eat();
		obj.sound();


	}

}
