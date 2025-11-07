package methodsandconstructor;

public class oddevenwithmethod {
	public String oddEven() {
		int num=10;
		String exp=(num%2==0)?"even":"odd";
		return exp;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		oddevenwithmethod obj=new oddevenwithmethod();
	    System.out.println("Answer="+(obj.oddEven()));
	    //or
	    String newexp=obj.oddEven();
	    System.out.println((newexp));

	}

}
