package operatorspkg;

public class incrementoperator {
	public static void main(String args[]) {
		//increment postfix
		int A=20;
		int x=A++;
		System.out.println(x+"\n"+A);
		
		//increment prefix
		int y=++A;
		System.out.println(y+"\n"+A);
		
		//decrement postfix
		int z=A--;
		System.out.println(z+"\n"+A);
		
		//decrement prefix
	     int w=--A;
		System.out.println(w+"\n"+A);
		
		
	}

}
