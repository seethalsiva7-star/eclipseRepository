package Oops;

public class MethodoverloadingPoly {
	public void add() {
		int a,b,s;
		a=10;b=30;
		s=a+b;
		System.out.println(s);
	}
	public int add(int a,int b,int c) {
		int  sum=a+b+c;
		return sum;
	}
	public void add(int x,int y,float z) {
		float sum=x+y+z;
		System.out.println("sum"+sum);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodoverloadingPoly ob=new MethodoverloadingPoly();
		System.out.println(ob.add(78, 50, 45));
		ob.add();
		ob.add(50, 90, 80.0f);
		

	}

}
