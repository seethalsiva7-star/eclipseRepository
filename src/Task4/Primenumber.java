package Task4;

import java.util.Scanner;

public class Primenumber {
	public static void primenum(int num) {
		int count=0;
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
			  count++;
			}
		}
		if(count==2) {
			System.out.println(num+" is a prime number");
		}
		else {
			System.out.println(num+" is not a prime number");
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("enter the number: ");
		int n=scan.nextInt();
		primenum(n);

	}

}
