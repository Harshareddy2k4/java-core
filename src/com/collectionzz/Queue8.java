package com.collectionzz;

import java.util.Deque;
import java.util.LinkedList;

public class Queue8 {

	public static void main(String[] args) {
		Deque<Integer> dq = new LinkedList<>();

		dq.addFirst(10);
		dq.addLast(20);
		dq.addFirst(5);
		dq.addLast(30);
		System.out.println(dq.reversed());

	}

}
