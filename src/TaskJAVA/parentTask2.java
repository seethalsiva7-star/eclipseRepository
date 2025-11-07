package TaskJAVA;
class Parent {
    void displayParent() {
        System.out.println("This is parent class");
    }
}

// Child class inheriting Parent
class Child extends Parent {
    void displayChild() {
        System.out.println("This is child class");
    }
}

public class parentTask2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Parent p = new Parent();
	        p.displayParent();

	        // 2. Method of child class by object of child class
	        Child c = new Child();
	        c.displayChild();

	        // 3. Method of parent class by object of child class
	        c.displayParent();

	}

}
