package com.collectionzz;

import java.util.LinkedList;
import java.util.Queue;

public class Queue2 {

	public static void main(String[] args) {
		Queue<String> q = new LinkedList<>();

		q.offer("Java");
		q.offer("Python");
		q.offer("SQL");
		System.out.println(q);
		System.out.println(q.poll());
		System.out.println(q);

	}

}
