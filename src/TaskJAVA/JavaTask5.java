package TaskJAVA;
class S_Shapes{
	public double calculatearea() {
		return 0;
	}

	
}
class C_circle extends S_Shapes{
	 double radius;
	C_circle(double radius) {
		this.radius=radius;
	}
	@Override
	public double calculatearea() {
		return Math.PI*radius*radius;
	}
}
class R_Rectangle extends S_Shapes{
	double length,breadth;
	R_Rectangle(double length,double breadth) {
		this.breadth=breadth;
		this.length=length;
	}
	@Override
	public double calculatearea() {
		return length*breadth;
	}
	
}
class T_Triangle extends S_Shapes{
	 double base,height;
	 T_Triangle(double base,double height) {
		this.base=base;
		this.height=height;
	}
	@Override
	public double calculatearea() {
		return 0.5* base*height;
	}
}

public class JavaTask5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		S_Shapes C_circle  =new C_circle(3);
		S_Shapes R_Rectangle =new R_Rectangle(4.8,6);
		S_Shapes T_Triangle =new T_Triangle(3,6);
				System.out.println("area of circle:"+C_circle.calculatearea());
				System.out.println("area of rectangle:"+R_Rectangle.calculatearea());
				System.out.println("area of T_Triangle:"+T_Triangle.calculatearea());

	}


	}


