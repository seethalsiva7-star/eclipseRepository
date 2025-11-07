package TaskJAVA;

import java.util.Scanner;

public class Arraymaxminwrk2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("enter the size of the array: ");
		int array=scan.nextInt();
		
		int[]arr=new int [array];
		System.out.println("enter the elements of the array: ");
		for(int i=0;i<array;i++) {
			arr[i]=scan.nextInt();
		}
		int max=arr[0];
		int min=arr[0];
		for(int i=1;i<array;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			else if(arr[i]<min) {
				min=arr[i];
			}
			
		}
		System.out.println("max value="+max);
		System.out.println("minimum value="+min);
		
				
				

	}

}
