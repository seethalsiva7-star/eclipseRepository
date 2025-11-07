package operatorspkg;

public class Logicalnotwork {
	public static void main(String args[]) {
		int num1=5,num2=8;
		boolean a=num1!=num2;
		boolean b= num1>num2;
		System.out.println(a+"\n"+b);//a=true,b=false
		
		System.out.println(a||b);//true
		
		System.out.println(!(a||b));//false
		
		System.out.println(a&&b);//false
		
		System.out.println(!(a&&b));//true
		
		System.out.println(!((a||b)&&(a||b)));//false
		
		System.out.println(!(a&&b)||(a&&b));//true
		
		
		
		
		
		
		
		
				
	}

}
