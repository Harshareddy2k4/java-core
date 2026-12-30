package com.collectionsp;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

//13. Sort an ArrayList in descending order.
public class Practice13 {

	public static void main(String[] args) {
		List<Integer> num = new ArrayList<>();
		num.add(10);
		num.add(69);
		num.add(30);
		num.add(40);
		num.add(50);
		num.add(60);
		num.add(70);
		num.add(80);
		num.sort(Comparator.reverseOrder());
		System.out.println(num);

	}

}
