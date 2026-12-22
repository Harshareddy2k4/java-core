package com.collectionzz;

import java.util.LinkedList;
import java.util.Queue;

public class Queue4 {

	public static void main(String[] args) {
		Queue<Integer> q = new LinkedList<>();

		q.add(100);
		q.add(200);
		q.add(300);
		System.out.println(" First Element :" + q.element());
		System.out.println(" Removed :" + q.remove());
		System.out.println(" Queue :" + q);

	}

}
