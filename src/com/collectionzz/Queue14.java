package com.collectionzz;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Queue14 {

	public static void main(String[] args) throws Exception {
		BlockingQueue<Integer> q = new ArrayBlockingQueue<>(3);

		q.put(10);
		q.put(20);
		q.put(30);
		System.out.println(q);
		System.out.println(q.take());

	}

}
