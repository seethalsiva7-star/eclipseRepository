package TaskJAVA;
class Shape{
	public void area() {
		System.out.println("area of shape is not defined");
		
	}
}
class Triangles extends Shape{
	private double base,height;
	public Triangles(double base,double height) {
		this.base=base;
		this.height=height;
	   
	}
	@Override
	public void area() {
		double result=0.5*base*height;
		System.out.println("area of triangle:"+result);
	}
	
	
}
class circles extends Shape{
	private double radius;
	public circles(double radius) {
		this.radius=radius;
	}
	@Override
	public void area() {
		double result=Math.PI*radius*radius;
		System.out.println("area of circle:"+result);
	}
}
class rectangle extends Shape{
	private double length,breadth;
	public rectangle(double length,double breadth) {
		this.breadth=breadth;
		this.length=length;
	}
	@Override
	public void area() {
		double result=length*breadth;
		System.out.println("area of rectangle:"+result);
	}
	
}

public class Task6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Triangles ob=new Triangles(10,5);
		circles ob1=new circles(7);
		rectangle ob2=new rectangle(8,4);
		ob.area();
		ob1.area();
		ob2.area();
		
		

	}

}
