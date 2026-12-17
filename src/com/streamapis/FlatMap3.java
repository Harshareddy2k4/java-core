package com.streamapis;

import java.util.Arrays;
import java.util.List;

public class FlatMap3 {

	public static void main(String[] args) {
		List<List<Integer>> numbers = Arrays.asList(
	            Arrays.asList(1, 2),
	            Arrays.asList(3, 4)
	        );
		System.out.println("USING MAP :");
		numbers.stream().map(n->n.stream())
		.forEach(System.out::println);
		
		System.out.println("USING FLATMAP :");
		numbers.stream().flatMap(n->n.stream())
		.forEach(System.out::println);

	}

}
