package com.streamapis;

import java.util.Arrays;
import java.util.List;

public class Skip1 {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(10, 20, 30, 40, 50);
		num.stream().skip(2).forEach(System.out::println);

	}

}
