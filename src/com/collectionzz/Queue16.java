package com.collectionzz;

import java.util.concurrent.PriorityBlockingQueue;

public class Queue16 {

	public static void main(String[] args) {
		PriorityBlockingQueue<Integer> q = new PriorityBlockingQueue<>();

		q.add(50);
		q.add(10);
		q.add(30);
		while (!q.isEmpty()) {
			System.out.println(q.poll());
		}

	}

}
