package Oops;
public class ThisMethod {

	String name;
	int rollno;
public ThisMethod(String name,int rollno) {
	this.name=name;
	this.rollno=rollno;
}
public void display() {
	System.out.println("Name:"+name);
	System.out.println("Roll no:"+rollno);
}



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ThisMethod obj=new ThisMethod("seethal",36);
		obj.display(); 
		
		

	}

}
