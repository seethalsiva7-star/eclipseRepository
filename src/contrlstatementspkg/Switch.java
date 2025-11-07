  package contrlstatementspkg;

public class Switch {

	public static void main(String[] args) {
		int month=12;
		switch(month) {
		case 12:
			System.out.println("january");
		
		case 11:
			System.out.println("february");
		
		
		case 10:
			System.out.println("march");
		
		case 9:
			System.out.println("april");
		case 8:
			System.out.println("may");
		case 7:
			System.out.println("june");
		case 6:
			System.out.println("july");
		case 5:
			System.out.println("august");
		case 4:
			System.out.println("september");
		case 3:
			System.out.println("october");
		case 2:
			System.out.println("november");
		case 1:
			System.out.println("december");
		break;
		
		
		default:
			System.out.println("month is not supported");
		
		}
		
		//work
		String months="january";
		switch(months) {
		case "january" :
			System.out.println("january");
		break;
		case "feb":
			System.out.println("february");
		
		break;
		case "march":
			System.out.println("march");
		break;
		case "april":
			System.out.println("april");
		break;
		case "may":
			System.out.println("may");
			break;
		case "june":
			System.out.println("june");
			break;
		case "july":
			System.out.println("july");
			break;
		case "august":
			System.out.println("august");
			break;
		case "sep":
			System.out.println("september");
			break;
		case "october":
			System.out.println("october");
			break;
		case "november":
			System.out.println("november");
			break;
		case "december":
			System.out.println("december");
		break;
		
		
		default:
			System.out.println("month is not supported");
		

	}}}


