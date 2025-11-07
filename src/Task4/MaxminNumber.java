package Task4;

import java.util.Scanner;

public class MaxminNumber {
	public static void maxnumber(int a,int b,int c) {
		int max;
		if(a>b&& a>c) {
			max=a;
		}
		else if(b>c) {
			max=b;
			
		}
		else {
			max=c;
		}
		System.out.println("the max number is: "+max);
		
	}
	public static void minnumber(int a,int b,int c) {
		int min;
		if(a<b && a<c) {
			min=a;
		}
		else if(b<c) {
			min=b;
		}
		else {
			min=c;
		}
		System.out.println("the min number is: "+min);
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the first number: ");
		int num1=sc.nextInt();
		System.out.println("enter the second number: ");
		int num2=sc.nextInt();
		System.out.println("enter the third number: ");
		int num3=sc.nextInt();
		
		maxnumber(num1,num2,num3);
		minnumber(num1,num2,num3);

	}

}
