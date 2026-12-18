package com.streamapis;

import java.util.Arrays;
import java.util.List;

public class Reduce5 {

	public static void main(String[] args) {
		List<String> names =
		        Arrays.asList("Java", "Python", "SQL");
		String result = names.stream().reduce(" ", (a, b) -> a + b);
		System.out.println(result);

	}

}
