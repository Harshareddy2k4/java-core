package com.streamapis;
//Stream API's ->distinct method() using filter() and forEach()

import java.util.Arrays;
import java.util.List;

public class Distinct3 {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(10, 15, 20, 15, 30, 20, 40);
		numbers.stream()
		.filter(n -> n % 3 == 0)
		.distinct()
		.forEach(System.out::println);

	}

}
