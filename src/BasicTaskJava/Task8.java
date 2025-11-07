package BasicTaskJava;

import java.util.Scanner;

public class Task8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan=new Scanner(System.in);
		System.out.println("enter the number : ");
		int num=scan.nextInt();
		String res=(num%2==0) ?"even":"odd";
		System.out.println("the number is : "+res);
		
		
		

	}

}
