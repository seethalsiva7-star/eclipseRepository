package arraypkg;

import java.util.Scanner;

public class scannermultidimensionarray {
	public static void main(String args[]) {
		Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter number of rows:");
		int row=scan.nextInt();
		System.out.println("enter number of column:");
		int column=scan.nextInt();
		
		int a[][]=new int [row][column];
		System.out.println("Enter array elements:");
		for(int i=0;i<row;i++) {
			for(int j=0;j<column;j++) {
				a[i][j] = scan.nextInt();
	            }
	        }

	        // Displaying the array
	        System.out.println("\nThe array elements are:");
	        for (int i = 0; i < row; i++) {
	            for (int j = 0; j < column; j++) {
	                System.out.print(a[i][j] + " ");
	            }
	            System.out.println();
	        }
				
			}
			
		}
		
	


