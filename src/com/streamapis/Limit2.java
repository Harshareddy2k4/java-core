package com.streamapis;
//Stream API's -> Limit() using Strings

import java.util.Arrays;
import java.util.List;

public class Limit2 {

	public static void main(String[] args) {
		List<String> name = Arrays.asList("Harsha", "nandhini", "vyshu", "sahithi", "siri", "varshitha");
		name.stream().limit(3).forEach(System.out::println);

	}

}
