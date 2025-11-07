package ExceptionThreadpkg;

import java.util.TreeSet;

public class Treesetcollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//value stored in ascending order
		TreeSet <String> ob=new TreeSet<String>();
		ob.add("Nadha");
		ob.add("Adhithya");
		ob.add("majidha");
		ob.add("Geethu");
		for(String data:ob) {
			System.out.println(data);
		}

	}

}
