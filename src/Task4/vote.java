package Task4;

import java.util.Scanner;

public class vote {
	public static void voteAge(int age) {
	
		if(age>=18) {
			System.out.println("you are eligible");
		}
		else {
			System.out.println("you are not eligible");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("enter your age: ");
		int age=scan.nextInt();
		voteAge(age);

	}

}
