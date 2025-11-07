package methodsandconstructor;

import java.util.Scanner;

public class Multiplicationwithscanner {
	public static void printTable(int num){
		System.out.println(num);
		for(int i=1;i<=10;i++) {
			System.out.println(i+"*"+num+"="+(num*i));
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Multiplicationwithscanner obj=new Multiplicationwithscanner();
		
		//obj.printTable();
		
		Scanner scan=new Scanner(System.in);
		System.out.println("enter a number to print its multiplication table:");
		int num=scan.nextInt();
		
		printTable(num);
		
		//System.out.println("multiplication of two number="+multiplicationOfNumbers(num));
		
	
		

	}

}
