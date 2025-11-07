package ExceptionThreadpkg;

import java.util.Iterator;
import java.util.Vector;

public class Vectorclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector li=new Vector();
		li.add("chaithra");
		li.add(10);
		li.add("java");
		li.add("arya");
		li.add(20);
		li.add(10);
		System.out.println(li);
		//sequencially
		Iterator itr=li.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
			
		}

	}

}
