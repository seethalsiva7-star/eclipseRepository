package contrlstatementspkg;

public class Ifelseladder {

	public static void main(String[] args) {
		String browser="chrome";
		if(browser=="safari") {
			System.out.println("The browser is safari");
		}
		else if(browser=="edge") {
			System.out.println("The browser is edge");
				
			}
		else if(browser=="chrome") {
			System.out.println("the browser is chrome");
		}
		
	else {
		System.out.println("not a supported browser");
	}
		
		//work 1
		int mark=88;
		
		if(mark>=90) {
			System.out.println("grade is A");
		}	
		else if(mark>=70 && mark<=89) {
			System.out.println("grade is B");
		
			
		}
		else if(mark>=50 && mark<=69) {
			System.out.println("grade is c");
		}
		else  {
			System.out.println("grade is D");
		}
		
		//work 2
		int i=22;
		if(i==10) {
			System.out.println("i is 10");
		}
		else if(i==15) {
			System.out.println("i is 15");
		}
		else if(i==20) {
			System.out.println("i is 20");
		}
		else {
			System.out.println("i is not present");
		}
		
		

	}

}
