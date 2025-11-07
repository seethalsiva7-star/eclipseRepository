package Task4;

public class copyconstructor {
      int multiplication;
      
	public copyconstructor(int num,int num1 ) {
		multiplication=num*num1;
	}
	public void display() {
		System.out.println("multiplication of num and num1 is: "+multiplication);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		copyconstructor ob=new copyconstructor(4,5);
		ob.display();
		copyconstructor ob1=ob;
		ob1.display();

	}

}
