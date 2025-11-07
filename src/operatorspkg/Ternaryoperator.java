package operatorspkg;

public class Ternaryoperator {
	public static void main(String args[]){
		int a=10;
		  int res = a>0 ? 0 :1;
		System.out.println("value="+res);
		
		int b= -10;
		int res1= b>0 ? 0 :1;
		System.out.println("value="+res1);
		
		
		
		
		
		//work of ternary operator
		int n1=4,n2=6;
		int res2=(n1>n2)?(n1+n2):(n1-n2);
		System.out.println("value="+res2);
		
		int number=-8;
		String result=(number>0)? "positive number": "negative number";
		System.out.println("result="+result);
		
		
	}

}


        
