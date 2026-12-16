package com.streamapis;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Collect4 {

	public static void main(String[] args) {
		List<String> names = Arrays.asList(
	            "Apple", "Ant", "Ball", "Bat", "Cat"
	        );
		Map<Character,List<String>> result = names.stream()
				.collect(Collectors.groupingBy(n->n.charAt(0)));
		System.out.println(result);

	}

}
