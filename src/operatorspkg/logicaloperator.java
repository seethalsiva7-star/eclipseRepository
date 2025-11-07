package operatorspkg;

public class logicaloperator {
	public static void main(String args[]){
		int a=10,b=20;
		boolean res=a>b;
		boolean res1=a!=b;
		System.out.println(res+"\n"+res1);
		System.out.println(!res);//logical NOT(!)
		System.out.println(res&&res1);//logical AND(&)
		System.out.println(res||res1);//logical OR(||)
		 
		
		
	}

}
