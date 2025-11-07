package TaskJAVA;

public class Nestedswitchwrk1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int school=2;
		char department='b';
		switch(school) {
		case 1:System.out.println("school of computer science");
		switch(department) {
		
		case 'a':System.out.println("Department of information");
		break;
		case'b':System.out.println("Department of machine learning");
		break;
		default:System.out.println("invalid value");
		}
		break;
		
		case 2:System.out.println("school of business");
		switch(department) {
		case'a':System.out.println("Department of commerce");
		break;
		case'b':System.out.println("Department of purchasing");
		break;
		
		default:System.out.println("invalid value");
		}
		break;
		
		case 3:System.out.println("school of engineering");
		switch(department) {
		case 'a':System.out.println("Department of mechanical engineering");
		break;
		case'b':System.out.println("Department of mechatronic engineering");
		break;
		default:System.out.println("invalid value");
		
		}
		
		
		}

	}

}
