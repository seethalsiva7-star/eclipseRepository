package operatorspkg;

public class unaryoperator {
	public static void main(String args[] ){
		//unary minus(-)
		int num =3;
		System.out.println(-num);
		
		//not operator
		boolean count=true;
		System.out.println(!true);
		
		//increment(++) post
		int i=6;
		i++;
		System.out.println(i);
		
		//pre
		int j=7;
		++j;
		System.out.println(j);
		
		//decrement post
		int k=6;
		k--;
		System.out.println(k);
		
		//decrement pre
		int a=9;
		--a;
		System.out.println(a);

		//bitwise
		int b=4;
	       
		System.out.println(~b);
		
		//relational operator
		int x=5,y=4,z=3;
		boolean r1=x>y;
		boolean r2=y>=z;
		System.out.println(r1+"\n"+r2);
		
		boolean r3=x<y;
		boolean r4=y<=z;
		System.out.println(r3+"\n"+r4);
		
		boolean r5=x==y;
		boolean r6=y!=z;
		System.out.println(r5+"\n"+r6);
		
		//assignment operator
		int num1=200,num2=50;
		num1+=num2;
		System.out.println(num1);
		num2*=num1;
		System.out.println(num2);
		
		//increment operator postfix
		int A=20;
		int s=a++;
		System.out.println(s);
		 
		
	}

}
