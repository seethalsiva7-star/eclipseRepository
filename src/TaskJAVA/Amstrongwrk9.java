package TaskJAVA;

public class Amstrongwrk9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Armstrong numbers betweeen 1 and 500 are:");
		
		for(int i=1;i<=500;i++) {
			int number=i;
			int sum=0;
			
			while(number!=0) {
				int digit=number%10;
				sum+=digit*digit*digit;
				number/=10;
			}
			if(sum==i) {
				System.out.println(i);
				
			}
		}

	}

}
