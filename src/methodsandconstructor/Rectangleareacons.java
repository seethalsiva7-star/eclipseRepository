package methodsandconstructor;

public class Rectangleareacons {
	//instance variable
	int length,breadth;
	float areaofrect;
	
	//default constructor
	public Rectangleareacons() {
		length=12;
		breadth=3;
		areaofrect=length*breadth;
		System.out.println("area of rectangle="+areaofrect);
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rectangleareacons obj=new Rectangleareacons();
		

	}

}
