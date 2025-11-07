package TaskJAVA;

import java.util.Scanner;

public class Reversethearray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("enter the number of the element in the array: ");
		int n=scan.nextInt();
		int[]arr=new int[n];
		System.out.println("enter the  element in the array: ");
		for(int i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		for(int i=0;i<n/2;i++) {
			int temp=arr[i];
			arr[i]=arr[n-i-1];
			arr[n-i-1]=temp;
		}
		System.out.println("reversed array: ");
		for(int i=0;i<n;i++) {
			System.out.println(arr[i]+" ");
		}
		
		}

	}


