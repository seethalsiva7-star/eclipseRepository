package ExceptionThreadpkg;

public class FinallyTry {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr1[]= {1,2,3,4,5,6};
		int a=10,b=0;
		
		try {
		System.out.println(a/b);
		System.out.println(arr1[6]);
		}
		catch(Exception e) {
			System.out.println(e);
			
		}
		finally{
			for(int i=0;i<arr1.length;i++) {
			System.out.println(arr1[i]);
			
		}

	}}

}
