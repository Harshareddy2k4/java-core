package com.Test;
import java.util.Stack;
public class Fun {

	    public static void main(String[] args) {
	    	 Stack<Integer> s = new Stack<>();

	         s.push(10);
	         s.push(20);
	         s.push(30);
	         s.push(40);

	         System.out.println(s);

	         s.pop();
	         System.out.println(s);

	         s.remove(1);
	         System.out.println(s);
	      
	    }
}
