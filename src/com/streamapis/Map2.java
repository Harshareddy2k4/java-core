package com.streamapis;
//Stream API's ->map() 2

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Map2 {

	public static void main(String[] args) {
		List<Integer> squ = Arrays.asList(1, 2, 3, 4, 5, 69);
		List<Integer> result = squ.stream().map(n -> n * n).collect(Collectors.toList());
		System.out.println(result);

	}

}
