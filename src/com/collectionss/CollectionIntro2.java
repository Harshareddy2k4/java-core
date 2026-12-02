package com.collectionss;

import java.util.ArrayList;
import java.util.List;

public class CollectionIntro2 {

	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList<>();
		numbers.add(69);
		numbers.add(45);
		numbers.add(33);
		numbers.add(4);
		numbers.add(7);
		System.out.println(numbers);
		int sum =0;
		for(int arr:numbers) {
			sum+=arr;
		}
		System.out.println("SUM OF ELEMENTS IN COLLECTION :"+sum);
	}

}
