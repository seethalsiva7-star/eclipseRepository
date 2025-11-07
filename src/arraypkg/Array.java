package arraypkg;

public class Array {
	public static void main(String args[]) {
		int arr[]=new int[5];
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[3]=40;
		arr[4]=50;//initialization
		//random access
		System.out.println("value in index[2]="+arr[2]);
		
		for(int i=0;i<5;i++) {
			System.out.println(arr[i]);//sequential access
		}
		//declaration with initialization
		int a[]= {1,2,3,4,5,6};
		System.out.println("value in index[2=]"+arr[2]);
		
		for(int i=0;i<6;i++) {
			System.out.println(a[i]);
			}
		for(int data:a) {
			System.out.println("datas in a="+data);
		}
	}
	

}
