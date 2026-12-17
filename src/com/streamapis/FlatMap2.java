package com.streamapis;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FlatMap2 {

	public static void main(String[] args) {
		List<List<String>> name = Arrays.asList(
				  Arrays.asList("Java", "Python"),
		            Arrays.asList("C", "C++"),
		            Arrays.asList("HTML", "CSS"));
			name.stream().flatMap(n->n.stream().sorted(Comparator.reverseOrder())
					.skip(1)).sorted()
			.forEach(System.out::println);
	}

}
