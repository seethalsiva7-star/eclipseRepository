package TaskJAVA;

import java.util.Scanner;

public class Threenumberswrk6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println(" enter first number:");
		int num1=sc.nextInt();
		System.out.println(" enter second number:");
		int num2=sc.nextInt();
		System.out.println(" enter third number:");
		int num3=sc.nextInt();
		
		if(num1>num2) {
			System.out.println("the greatest is:"+num1);
		}
		else if(num2>num3) {
			System.out.println("The greatest is: "+num2);
		}
		else {
			System.out.println("The greatest is :"+num3);
		} 
			
		
		

	}

}
