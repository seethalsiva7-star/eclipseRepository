package stringpkg;

public class Stringmethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//string length
		String s1="seethal";
		System.out.println(s1.length());
		
        //string charAt
		String s2="environment";
		char c=s2.charAt(5);
		System.out.println(c);
		
		
		//string compareTo
		String s3="hello";
		String s4="melko";
		String s5="hellm";
		String s6="flag";
		String s7="flag";

		System.out.println(s3.compareTo(s4));//less than
		System.out.println(s6.compareTo(s7));//equal
		System.out.println(s4.compareTo(s5));//greater than
		
		//string concat
		String s8="gayathri";
		String s9="manoj";
		System.out.println(s8.concat(s9));
		
		
		//contains
		String s10="java is  a high level programming language";
		System.out.println(s10.contains("high level"));
		
		//equals
		String s11="hello";
		String s12="hello";
		String s13="HELLO";
		String s14="go";
		System.out.println(s11.equals(s12));//both same
		System.out.println(s13.equals(s14));//case is not same
		System.out.println(s13.equals(s14));//content is not matched
		
		//String equal ignore case
		String s15="hello";
		String s16="hello";
		String s17="HELLO";
		System.out.println(s15.equalsIgnoreCase(s17));
		
		//String tolowercase
		String s18="GAYATHRI";
		System.out.println(s18.toLowerCase());
		
		//String touppercase
		String s19="gayathri";
		System.out.println(s19.toUpperCase());
		
		//get bytes
		String s20="ABCDEFG";
		byte b[]=s20.getBytes();
		for(int i=0;i<b.length;i++) {
			System.out.println(b[i]);
		}
		
		//substring
		String s21="seethal";
		System.out.println(s21.substring(4));
		System.out.println(s21.substring(2,5));
		
		//starts with
		String s22="keerthana is beautiful";
		System.out.println(s22.startsWith("the"));
		System.out.println(s22.startsWith("keerthana"));
		System.out.println(s22.startsWith("kee"));
		
		//ends with
		String s23="keerthana is a pure hearted girl";
		System.out.println(s23.endsWith("the"));
		System.out.println(s23.endsWith("girl"));
		System.out.println(s23.endsWith("hearted"));
		
		//replace
		String s24="java contains oops";
		System.out.println(s24.replace("contains", "has"));
		
		//trim
		String s25="java is high level ";
		System.out.println(s25+"   programming language");
		System.out.println(s25.trim()+" programming language");
		
	
		
	}
	
	

}
