package TaskJAVA;

import java.util.Scanner;

public class Conditionwrk4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println(" enter first number:");
		int num1=sc.nextInt();
		System.out.println(" enter second number:");
		int num2=sc.nextInt();
		System.out.println(" enter third number:");
		int num3=sc.nextInt();
		System.out.println(" enter four number:");
		int num4=sc.nextInt();
		
		if(num1==num2&& num2==num3 && num3==num4 ) {
			System.out.println("all numbers are equal");
			
		}
		else {
			System.out.println("not equal");
			
		}
		

	}

}
