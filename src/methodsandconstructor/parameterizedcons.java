package methodsandconstructor;

public class parameterizedcons {
	float areaofrectangle;
	
	public parameterizedcons(int a,int b) {
		areaofrectangle=a*b;
		System.out.println("Area of rectangle="+areaofrectangle);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		parameterizedcons ob=new parameterizedcons(4,6);

	}

}
