package com.collectionsp;

import java.util.ArrayList;
import java.util.List;

//12. Sort an ArrayList in ascending order.
public class Practice12 {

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
		num.sort(null);
		System.out.println(num);

	}

}
