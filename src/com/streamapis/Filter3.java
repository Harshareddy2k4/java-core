package com.streamapis;
//Stream Api's -> filter() using String

import java.util.Arrays;
import java.util.List;

public class Filter3 {

	public static void main(String[] args) {
		List<String>name = Arrays.asList("vyshu","sahithi","pooja","siri");
		name.stream().filter(names->names.startsWith("s"))
		.forEach(System.out::println);

	}

}
