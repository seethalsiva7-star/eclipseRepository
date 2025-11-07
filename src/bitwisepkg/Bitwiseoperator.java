package bitwisepkg;

public class Bitwiseoperator {
	public static void main(String args[]) {
		int x=4,y=-15;
		System.out.println("4|15="+(x|y));
		System.out.println("4&15="+(x&y));
		System.out.println("4^15="+(x^y));
		System.out.println("~4="+(~x));
		System.out.println("~15="+(~y));
		
		
		
		//shift operator
		System.out.println(x<<2);
		System.out.println(x>>2);
		System.out.println(x>>>2);
		
		System.out.println(y<<2);
		System.out.println(y>>2);
		System.out.println(y>>>2);
		
		System.out.println(Integer.toBinaryString(x));
	}

}
