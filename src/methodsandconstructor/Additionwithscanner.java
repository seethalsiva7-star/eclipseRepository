package methodsandconstructor;

import java.util.Scanner;

public class Additionwithscanner {
	
	// 4.function with return type and with parameter
	
	public int sum(int a,int b,int c) {
		int add=a+b+c;
		return add;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Additionwithscanner obj=new Additionwithscanner();
		
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the first number:");
		int num1=scan.nextInt();
		System.out.println("Enter the second number:");
		int num2=scan.nextInt();
		System.out.println("Enter the third number:");
		int num3=scan.nextInt();
		
		System.out.println("sum="+obj.sum(num1,num2,num3));
		
		
		
		

	}

}
