package com.streamapis;
//Stream API's ->sort() elements in reverse order

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Sort2 {

	public static void main(String[] args) {
		List<Integer>num = Arrays.asList(10,20,30,40,50);
		num.stream().sorted(Comparator.reverseOrder())
		.forEach(System.out::println);

	}

}
