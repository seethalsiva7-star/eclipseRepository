package mappkg;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer,String> ob=new HashMap<Integer,String>();
		ob.put(1, "anu");
		ob.put(2,"arya");
		ob.put(4,"ammu");
		ob.put(5, "amrutha");
		System.out.println(ob);
		Set mapset=ob.entrySet();
		Iterator itr=mapset.iterator();
		while(itr.hasNext()) {
			Map.Entry entry=(Map.Entry)  itr.next();//type casting
			System.out.println(entry.getKey()+" "+entry.getValue());
			
		}
 
	}

}
