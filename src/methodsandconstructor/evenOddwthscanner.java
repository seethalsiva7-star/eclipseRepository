package methodsandconstructor;

import java.util.Scanner;

public class evenOddwthscanner {
	public String oddEven() {
		int num=10;
        String exp = ((num % 2) == 0) ? "even" : "odd";
        return exp;
    }
	public String oddOrEven(){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();
		String exp1 = ((num % 2) == 0) ? "even" : "odd";
        return exp1;
	} 
		

    public static void main(String[] args) {
        //num = sc.nextInt(); // Take input from user

        oddevenwithmethod obj = new oddevenwithmethod();
        //oddevenwithmethod obj1=new oddevenwithmethod();
        System.out.println("Answer = " + obj.oddEven());
        System.out.println("number is "+obj.oddEven());

        // or store result in variable
        //String newexp = obj.oddEven();
        //System.out.println("The number is " + newexp);
	
}}
	
