package com.collectionsp;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

//Find the largest element in an ArrayList.
public class Practice5 {

	public static void main(String[] args) {
		List<Integer> num = new ArrayList<>();
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		num.add(60);
		num.add(70);
		num.add(80);
		Iterator<Integer> itr = num.iterator();
		int max = Integer.MIN_VALUE;
		while (itr.hasNext()) {
			int n = itr.next();
			if (n > max) {
				max = n;
			}
		}
		System.out.println(max);

	}

}
