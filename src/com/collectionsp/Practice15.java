package com.collectionsp;

import java.util.ArrayList;
import java.util.List;

//14. Find the second-largest element in an ArrayList.
public class Practice15 {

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
		for (int i = 0; i < num.size(); i++) {
			if (i == num.size() - 2) {
				System.out.println(num.get(i));
			}
		}

	}

}
