package methodsandconstructor;

public class copyconstructor {
	float areaofrect;
	
	 public copyconstructor(int a,int b) {
			areaofrect=a*b;
			
		}
		public void display() {
			System.out.println("Area of rectangle="+areaofrect);
			
		}

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			copyconstructor ob=new copyconstructor(3,6);
			ob.display();
			copyconstructor ob1=ob;
			ob1.display();
			
			
			

		}

	}
