package BasicTaskJava;

import java.util.Scanner;

public class Task9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan =new Scanner(System.in);
		System.out.println("enter the first number:");
		int num1=scan.nextInt();
		System.out.println("enter the second number:");
		int num2=scan.nextInt();
		System.out.println("enter the third number:");
		int num3=scan.nextInt();
		//int res=num1+num2;
		String res1=(num1+num2==num3)?"true":"false";
		System.out.println("the result is:"+res1);
		
		 

	}

}
