package basicpkg;

import java.util.Scanner;

public class withoutscannerclass {
	public static void main(String args[]) {
		String name;
		Scanner scan= new Scanner(System.in);
		System.out.println("enter your name:");
		name=scan.next();
		int id;
		System.out.println("enter your Id:");
		id=scan.nextInt();
		float total_mark;
		System.out.println("enter your total mark:");
		total_mark=scan.nextFloat();
		//to know data is stored or not
		System.out.println("name:"+name);
		System.out.println("id:"+id);
		System.out.println("total mark:"+total_mark);
	}

}
