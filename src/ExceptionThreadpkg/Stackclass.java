package ExceptionThreadpkg;

import java.util.Stack;

public class Stackclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack li=new Stack();
		//add elements
		li.push("seethal");
		li.push("geethu");
		li.push("sameehana");
		li.push("majidha");
		System.out.println(li);
		
		//remove top element
		li.pop();
		System.out.println(li);
		
		//Sequentially
		for(int i=0;i<li.size();i++) {
			System.out.println(li.get(i));
			
		}
		
		//top element
		System.out.println("the top element: "+(li.peek()));

	}

}
