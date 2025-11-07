package arraypkg;

import java.util.Scanner;

public class Scannersinglearray {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int size;
		System.out.println("Enter array size:");
		size=scan.nextInt();
		int a[] = new int[size];
		
		System.out.println("enter array elements:");
		for(int i=0;i<size;i++) {
			for(int j=0;j<size;j++) {
			a[i] = scan.nextInt();
		}
		for(int data :a) {
			System.out.println(data);
		}
		
		

	}}}


