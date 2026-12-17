package com.streamapis;

import java.util.Arrays;
import java.util.List;

public class FlatMap1 {

	public static void main(String[] args) {
		List<List<Integer>> num = Arrays.asList(
				Arrays.asList(10, 20, 30),
	            Arrays.asList(40, 50),
	            Arrays.asList(60, 70));
		List<Integer> result = num.stream()
                .flatMap(n -> n.stream())
                .toList();
		result.forEach(System.out::println);

	}

}
