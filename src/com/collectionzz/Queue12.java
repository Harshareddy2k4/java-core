package com.collectionzz;

import java.util.ArrayDeque;

public class Queue12 {

	public static void main(String[] args) {
		ArrayDeque<String> ad = new ArrayDeque<>();

		ad.addFirst("Java");
		ad.addLast("Python");
		ad.addFirst("C");
		System.out.println(ad);

	}

}
