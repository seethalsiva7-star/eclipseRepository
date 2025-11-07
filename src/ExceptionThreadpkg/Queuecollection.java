package ExceptionThreadpkg;

import java.util.Iterator;
import java.util.PriorityQueue;

public class Queuecollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue<String> ob=new PriorityQueue <String>();
		ob.add("aryanandha");
		ob.add("26");
		ob.add("amaya");
		ob.add("25");
		System.out.println(ob);
		Iterator itr=ob.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}

	}

}
