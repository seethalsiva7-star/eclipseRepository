package ExceptionThreadpkg;

import java.util.ArrayDeque;

public class ArraydequeueCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayDeque <String> ob=new ArrayDeque();
		ob.add("aryanandha");
		ob.add("26");
		ob.add("amaya");
		ob.add("25");
		System.out.println(ob);
		
		ob.poll();
		System.out.println(ob);
		
		ob.addFirst("ammu");
		ob.addLast("appu");
		System.out.println(ob);
		
		System.out.println("top element:"+ob.peek());
		System.out.println("first element:"+ob.peekFirst());
		System.out.println("last element:"+ob.peekLast());
		
		System.out.println("deleted element:"+ob.pollFirst());
		ob.pollLast();
		System.out.println(ob);

	}

}
