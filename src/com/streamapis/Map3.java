package com.streamapis;
//Stream API's ->map() using strings

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Map3 {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("sahithi", "supriya", "siri", "julie");
		List<String> result = names.stream().map(n -> n.toUpperCase()).collect(Collectors.toList());
		System.out.println(result);

	}

}
