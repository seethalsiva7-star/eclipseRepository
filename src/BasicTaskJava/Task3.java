package BasicTaskJava;

public class Task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int m=9;
		int n=5;
		int temp;
		System.out.println(m+"\t"+n);
		temp=m;
		m=n;
		n=temp;
		System.out.println(m+"\t"+n);
		
		
		//withoutswap
		int a=9,b=5;
		System.out.println("a="+a+"\t"+"b="+b);
		 
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("a="+a+"\t"+"b="+b);

	}

}
