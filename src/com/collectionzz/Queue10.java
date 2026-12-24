package com.collectionzz;

import java.util.Deque;
import java.util.LinkedList;

public class Queue10 {

	public static void main(String[] args) {
		Deque<String> dq = new LinkedList<>();

		dq.add("Java");
		dq.add("Python");
		dq.add("SQL");
		System.out.println(dq.peekFirst());
		System.out.println(dq.peekLast());
		System.out.println(dq);

	}

}
