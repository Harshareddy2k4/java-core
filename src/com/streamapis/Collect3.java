package com.streamapis;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Collect3 {

	public static void main(String[] args) {
		List<String> names = Arrays.asList(
	            "Rahul", "Kiran", "Ravi", "Arjun"
	        );
		String result = names.stream()
				.collect(Collectors.joining(" - "));
		System.out.println(result);

	}

}
