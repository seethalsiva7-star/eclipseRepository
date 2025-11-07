package TaskJAVA;

import java.util.Scanner;

public class Nestedifwrk1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=60;
		if(num<=100) {
			if(num>=50) {
				System.out.println(" less than 100");
			}
			else {
				System.out.println("greater than 50");
			}
		}
		else {
			System.out.println(" greater than 100");
		}
		
		
		//work 2
		Scanner  scan=new Scanner(System.in);
		System.out.println(" enter the age: ");
		int age= scan.nextInt();
		System.out.println(" enter the weight: ");
		int weight= scan.nextInt();
		
		
		if(age>=18 ) {
			if(weight>=50) {
				System.out.println("eligible to donate ");
			}
			else {
				System.out.println("you are not eligible to donate blood weight must be least 50");
			}
		}
		else {
			System.out.println(" not eligible to donate blood your age must be least 18");
			
		}
		

	}

}
