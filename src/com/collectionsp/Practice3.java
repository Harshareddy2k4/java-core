package com.collectionsp;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

//Print all elements using an Iterator.
public class Practice3 {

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
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

	}

}
