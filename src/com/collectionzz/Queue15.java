package com.collectionzz;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class Queue15 {

	public static void main(String[] args) throws Exception {
		BlockingQueue<String> q = new LinkedBlockingQueue<>();

		q.put("Java");
		q.put("Python");
		q.put("SQL");
		System.out.println(q);
		System.out.println(q.take());

	}

}
