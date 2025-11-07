package TaskJAVA;

public class Student {
	int Rollno;
	String Address;
	int phone_number;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student sam=new Student();
		
		System.out.println("sam Rollno: "+(sam.Rollno=34));
		System.out.println("sam addressr: "+(sam.Address="palakkad"));
		System.out.println("sam Phone number: "+(sam.phone_number=76554332));
		
		Student John=new Student();
		System.out.println("John rollno: "+(John.phone_number=987654398));
		System.out.println("John Phone number: "+(John.Rollno=9));
		System.out.println("John address: "+(John.Address="malappuram"));

	}

}
