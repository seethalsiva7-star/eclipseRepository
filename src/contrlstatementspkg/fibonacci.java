package contrlstatementspkg;

public class fibonacci {

	public static void main(String[] args) {
		
		int n1=0,n2=1;
		for(int i=1;i<=10;i++) {
			for(int j=1;j<=1;j++) {
				
				System.out.println(n1+" ");
				
			}
			int n3=n1+n2;
			n1=n2;
			n2=n3;
		}
		  

	}

}
