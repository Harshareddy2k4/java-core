package com.streamapis;
//Stream API's ->sort() using String

import java.util.Arrays;
import java.util.List;

public class Sort3 {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("vyshu","sahithi","siri","varshu");
			names.stream()
			.sorted()
			.forEach(System.out::println);
		
	}

}
