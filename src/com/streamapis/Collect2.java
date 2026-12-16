package com.streamapis;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Collect2 {

	public static void main(String[] args) {
		List<String> name = Arrays.asList(  "Java", "Python", "Java", "SQL", "Python");
		Set<String> result = name.stream()
				.collect(Collectors.toSet());
		System.out.println(result);
	}

}
