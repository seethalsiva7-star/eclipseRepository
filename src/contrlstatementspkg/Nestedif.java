package contrlstatementspkg;

public class Nestedif {
	public static void main(String args[]) {
		
		//syntax 3
		int num=19;
		if(num%2==0) {
			if(num>0) {
				System.out.println("The number is even and positive");
			}
			else {
				System.out.println("The number is even and negative");
			}
		
		
	}
		else {
			System.out.println("The number is odd");
		}
  
	//syntax 1
	int num1=10;
	if(num1%2 ==0) {
		if(num1>0) {
			System.out.println("the number is even and positive");
		}
	}
	
	//syntax 2
	int num2=30;
	if(num2%2==0) {
		if(num2>0) {
			System.out.println("the number is odd and positive");
		}
		else {
			System.out.println("the number is odd and negative");
		}
	}
}}


          