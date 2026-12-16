package com.streamapis;
//Stream API's ->distinct method()

import java.util.Arrays;
import java.util.List;

public class Distinct2 {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("HARSHA", "SIRI", "SAHITHI", "KARTHIK","SIRI");
		names.stream().distinct().forEach(System.out::println);

	}

}
