package com.collectionzz;

import java.util.ArrayList;

public class List3 {

	public static void main(String[] args) {
		ArrayList<Integer> numbers = new ArrayList<>();

		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		System.out.println(numbers);
		numbers.remove(0);
		System.out.println(numbers);

	}

}
