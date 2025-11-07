package operatorspkg;

public class Arithameticoperator {
	public static void main(String args[]) {
		int mod,num1,x,y,z,mul,sum,sub,exp,exp2;
		
		x=8;
		y=3;
		mod=x%y;
		System.out.println("mod="+mod);
		
		float div,num3,c;
		num3=20;
		c=5;
		div=num3/c;
		System.out.println("div="+div);
		
		x=4/2+8*4-(5+2)%3;
		System.out.println("x="+x);
		
		x=4;
		y=8;
		z=5;
		exp=x+z/x+(z%y)*(z-x);
		System.out.println("result="+exp);
		
		x=9;
		y=3;
		z=6;
		exp2=z/x+y*x-(y+x)%z;
		System.out.println("result="+exp2);
		
				

		
	}
	

}
