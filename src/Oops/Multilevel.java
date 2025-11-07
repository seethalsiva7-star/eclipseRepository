package Oops;
class A_animal{
	String color;
	public void eat() {
		System.out.println("eating...");
	}
}
class D_Dog extends A_animal{
	String breed="pug";
	public void sound() {
		System.out.println("barking.....");
	}
}
class P_Puppies extends D_Dog{
	int age=1;
	public void hobby() {
		System.out.println("playing");
	}
}

public class Multilevel {

	public static void main(String[] args) {
		P_Puppies obj=new P_Puppies();
		System.out.println("color="+(obj.color="grey"));
		System.out.println("breed="+(obj.breed));
		System.out.println("age="+(obj.age));
		obj.hobby();
		obj.sound();
		obj.eat();
	

	}

}
