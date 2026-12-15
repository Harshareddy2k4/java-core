package com.streamapis;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Skip3 {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(12,353,26,69,33,44);
		num.stream()
		.filter(n->n%2==1)
		.sorted(Comparator.reverseOrder())
		.skip(1)
		.forEach(System.out::println);

	}

}
