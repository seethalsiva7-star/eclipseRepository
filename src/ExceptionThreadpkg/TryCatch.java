package ExceptionThreadpkg;

//using TRY CATCH

public class TryCatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Try catch
				int arr1[]= {1,2,3,4,5,6};
				
				try {
				System.out.println(arr1[6]);
				}
				catch(Exception e) {
					System.out.println(e);
					
				}
				
				
				
				for(int i=0;i<arr1.length;i++) {
					System.out.println(arr1[i]);
					
				}

	}

}
