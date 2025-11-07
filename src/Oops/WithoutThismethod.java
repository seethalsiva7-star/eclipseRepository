package Oops;

public class WithoutThismethod {
	String name;
	int rollno;
public WithoutThismethod(String name,int rollno) {
	name=name;
	rollno=rollno;
}
public void display() {
	System.out.println("Name:"+name);
	System.out.println("Roll no:"+rollno);
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WithoutThismethod ob=new WithoutThismethod("seethal",36);
		ob.display();
		
		
	
		

	}

}
