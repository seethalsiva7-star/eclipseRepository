package stringpkg;

public class Stringtopic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char a[]= {'h','e','l','l','o'};
		System.out.println(a);
		
		//string array
		String name[]= {"nada","samee","smrithi","archu"};
		for(int i=0;i<name.length;i++) {
			System.out.println(name[i]);
		}
		
		//string literals-string constant pool
		String fname="anu";
		String lname="priya";
		System.out.println(fname+lname);
		
		String s="lum";
		String s1="lum";
		System.out.println(s==s1);
		
		//new keyword-heap memory
		String s2=new String("lum");
		String s3=new String("lum");
		System.out.println(s2.equals(s3));
		
		//string is immutable
		String value="luminar";
		value=value.concat("opens in calicut");
		System.out.println(value);// o/p=luminar opens in calicut
		
		
		String value1="luminar";
		value1.concat("opens in calicut");
		System.out.println(value1);// o/p=luminar
		
		//string buffer and string builder-mutable
		
		StringBuilder name1=new StringBuilder("Anjana");
		StringBuffer name2=new StringBuffer("nair");
		name1.append(name2);
		System.out.println(name1);
		name1.append("house");
		System.out.println(name1);
		

	}

}
