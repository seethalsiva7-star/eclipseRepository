package mappkg;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class TreeMapjava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap<Integer,String> ob=new TreeMap<Integer,String>();
		ob.put(1, "anu");
		ob.put(2,"zirya");
		ob.put(4,"neenu");
		ob.put(5, "marutha");
		System.out.println(ob);
		Set mapset=ob.entrySet();
		Iterator itr=mapset.iterator();
		while(itr.hasNext()) {
			Map.Entry entry=(Map.Entry)  itr.next();//type casting
			System.out.println(entry.getKey()+" "+entry.getValue());
			
		}
 

	}

}
