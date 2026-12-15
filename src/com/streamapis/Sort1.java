package com.streamapis;
//Stream API's ->sort()

import java.util.Arrays;
import java.util.List;

public class Sort1 {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(10, 23, 42, 22, 34, 56, 22, 43);
		num.stream().sorted().forEach(System.out::println);

	}

}
