package com.streamapis;

import java.util.Arrays;
import java.util.List;

public class Skip2 {

	public static void main(String[] args) {
		List<String> name = Arrays.asList("HARSHA", "KARTHIK", "ABHI");
		name.stream().skip(1).forEach(System.out::println);

	}

}
