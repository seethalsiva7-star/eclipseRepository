package contrlstatementspkg;

public class Nestedforloop {

	public static void main(String[] args) {
		int n=5;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		
		
		//work 2
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
        
		
		//work 3
		
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
		//work 4
		int num=1;
		for(int i=5;i>=num;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		
		//work 5
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(i+" ");
			}
			
			System.out.println();
			
		}
		     for(int i=1;i<=n;i++) {
			     for(int j=1;j<=i;j++) {
				   System.out.print(i+" ");
				   
			}
			      System.out.println();
		
			      //work 6
		
	}
				
				
}}
