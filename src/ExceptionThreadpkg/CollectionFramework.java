package ExceptionThreadpkg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CollectionFramework {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List li=new ArrayList();
		//arraylist<integer> li=new ArrayList<integer>();
		li.add("chaithra");
		li.add(10);
		li.add("java");
		li.add("arya");
		li.add(20);
		li.add(10);
		System.out.println(li);
		
		//random access
		System.out.println(li.get(4));
		//sequenctially access
		for(int i=0;i<li.size();i++) {
			System.out.println(li.get(i));
		}
		System.out.println("using while");
		System.out.println("-------------");
		
		//using iterator
		Iterator itr=li.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		//remove one element
		li.remove(4);
		System.out.println(li);
		//remove all elements
		li.removeAll(li);
		System.out.println(li);
		
		
		

	}

}
