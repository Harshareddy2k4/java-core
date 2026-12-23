package com.collectionzz;

import java.util.PriorityQueue;

public class Queue5 {

	public static void main(String[] args) {
		PriorityQueue<String> pq = new PriorityQueue<>();

		pq.add("Mango");
		pq.add("Apple");
		pq.add("Banana");
		while (!pq.isEmpty()) {
			System.out.println(pq.poll());

		}

	}

}
