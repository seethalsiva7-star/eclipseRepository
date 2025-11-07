package Mod1;

public class Student {
	//default access modifier
	String name="Anupama";
	int Rollno=20;
	
	//public access modifier
	public String name1="anupama";
	public int Rollno1=34;
	
	//private  access modifier
	private String name2="gatha";
	private int rollno2=45;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student ob=new Student();
	    System.out.println(ob.name1);
	    System.out.println(ob.Rollno1);
	    
		

	}

}
