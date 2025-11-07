package basicpkg;

public class instanceandstaticvar {
	//instance and static variable
	String name;
	int age;
	String email;
	 
	static String course="testing";
public static void main(String args[]) {
	//object creation
	instanceandstaticvar stud1 = new instanceandstaticvar();
   System.out.println("student name="+(stud1.name="anju"));
   System.out.println("student age="+(stud1.age=27));
   System.out.println("student  email="+(stud1.email="anju@gmail.com"));
   System.out.println("course="+course);
	
	instanceandstaticvar stud2 = new instanceandstaticvar();
	   System.out.println("student name="+(stud2.name="Dev"));
	   System.out.println("student age="+(stud2.age=28));
	   System.out.println("student  email="+(stud2.email="dev@gmail.com"));
	   System.out.println("course="+(course="developer"));
	   
	
}}
	


