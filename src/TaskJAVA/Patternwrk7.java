package TaskJAVA;

public class Patternwrk7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=10;j++) {
				System.out.print("*");
				
			}
			System.out.println();
			
		}
		
		
		//work 2
		int n=5;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
				
			}
			System.out.println();
			
		}
		
		
		//work 3
		int x=5;
		for(int i=1;i<=x;i++) {
			for(int j=i;j<x;j++) {
				System.out.print(" ");
				
			}
			for(int k=1;k<=i;k++) {
				System.out.print("*");
			}
			System.out.println();
			
		}
		
		//work 4
		int y=5;
		for(int i=1;i<=x;i++) {
			for(int j=i;j<x;j++) {
				System.out.print(" ");
				
			}
			for(int k=1;k<=(2*i-1);k++) {
				System.out.print("*");
			}
			System.out.println();
		}
			
		
			
		
		
		}
		
	}


