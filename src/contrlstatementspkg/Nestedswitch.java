package contrlstatementspkg;

public class Nestedswitch {

	public static void main(String[] args) {
		int quali=2;
		char course='b';
		switch(quali) {
		  case 1:System.out.println("PG");
		  switch(course) {
		  
		  case 'a':System.out.println("MBA");
		  break;
		  case 'b':System.out.println("MCA");
		  break;
		  case 'c':System.out.println("MTECH");
		  break;
		  
		  default:System.out.println("invalid value");
		}
		break;
		  case 2:System.out.println("UG");
		  switch(course) {
		  
		  case 'a':System.out.println("BBA");
		  break;
		  case 'b':System.out.println("BCA");
		  break;
		  case 'c':System.out.println("BTECH");
		  break;
		  
		  default:System.out.println("invalid value");
		}
		  break;
		  default:System.out.println("invalid value");
			
		  

}}}
