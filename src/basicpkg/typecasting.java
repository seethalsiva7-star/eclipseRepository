package basicpkg;

public class typecasting {
public static void main(String args[]) {
	 //widening type
	char val='B';
	int num=val;
	//System.out.println(num);
	float decimal=num;
	
	System.out.println(val+"\n"+num+"\n"+decimal);
	
	//narrow casting
	float value=98.8f;
	int num1=(int) value;
	char exp=(char) num1;
	System.out.println(value+"\n"+num1+"\n"+exp);
}
}
