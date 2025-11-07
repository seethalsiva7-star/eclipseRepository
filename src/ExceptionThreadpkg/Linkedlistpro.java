package ExceptionThreadpkg;

import java.util.Iterator;
import java.util.LinkedList;

public class Linkedlistpro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList <Integer> li=new LinkedList();
		li.add(10);
		li.add(20);
		li.add(100);
		li.add(39);
		System.out.println(li);
		//random access
		System.out.println(li.get(3));
		
		//Sequentially
		//for each
		for(int data:li) {
			System.out.println(data);
		}
		//simple for loop
		for(int i=0;i<li.size();i++) {
			System.out.println(li.get(i));
		}
		//remove elements
		li.remove(2);
		System.out.println(li);
		//while loop
		Iterator itr=li.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
			
		}
		//add all
		li.addAll(li);
		System.out.println(li);
		
		
		

	}

}
