package com.streamapis;
//Stream API's -> Limit() multiple methods

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Limit3 {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(10,34,22,44,34,33,15,69);
		num.stream().filter(n->n%3==0)
		.sorted(Comparator.reverseOrder())
		.limit(2)
		.forEach(System.out::println);

	}

}
