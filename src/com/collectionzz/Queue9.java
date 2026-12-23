package com.collectionzz;

import java.util.Deque;
import java.util.LinkedList;

public class Queue9 {

	public static void main(String[] args) {
		Deque<Integer> dq = new LinkedList<>();

		dq.add(10);
		dq.add(20);
		dq.add(30);
		dq.add(40);
		System.out.println(dq);
		dq.removeFirst();
		dq.removeLast();
		System.out.println(dq);

	}

}
