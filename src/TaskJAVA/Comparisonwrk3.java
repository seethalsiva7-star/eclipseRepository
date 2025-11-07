package TaskJAVA;

import java.util.Scanner;

public class Comparisonwrk3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner num= new Scanner(System.in);
		System.out.println("enter the first number: ");
		int number=num.nextInt();
		System.out.println("enter the second number: ");
		int number2=num.nextInt();
		if(number==number2) {
			System.out.println(number+"=="+number2);
			System.out.println(number+"<= "+number2);
			System.out.println(number+">="+number2);
			}
		else if(number<number2) {
			System.out.println(number+"!= "+number2);
			System.out.println(number+"<"+number2);
			System.out.println(number+">= "+number2);
			}
		
		else {
			System.out.println(number+"!=  "+number2);
			System.out.println(number+"< "+number2);
			System.out.println(number+">"+number2);
			
		}
			
			
		}
	
		

}
