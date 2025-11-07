package TaskJAVA;

public class Thirdworkaverage3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] number= {2,5,8,6,10,9};
		int sum=0;
		for(int num:number) {
			sum += num;
		}
		double average=(double) sum/number.length;
		System.out.println("average of array elements:"+average);

	}

}
