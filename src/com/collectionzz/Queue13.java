package com.collectionzz;

import java.util.ArrayDeque;

public class Queue13 {

	public static void main(String[] args) {
		ArrayDeque<Integer> ad = new ArrayDeque<>();

		ad.add(100);
		ad.add(200);
		ad.add(300);
		System.out.println(ad.reversed());
		System.out.println(ad.removeFirst());
		System.out.println(ad.removeLast());
		System.out.println(ad);
		System.out.println(ad.removeFirstOccurrence(200));
	}

}
