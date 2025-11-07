package TaskJAVA;

public class AverageArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] number= {2,5,8,6,10,9};
		int sum=0;
		for(int num:number) {
			sum += num;
		}
		double average=(double) sum/number.length;
		System.out.println("average of array elements:"+average);
		System.out.println("numbers greater than the average are:");
		for(int num:number) {
			if(num>average) {
				System.out.println(num);
			}
			
		}
		

	}

}
