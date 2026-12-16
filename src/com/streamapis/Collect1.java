package com.streamapis;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Collect1 {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(10,20,30,40,50,60);
		List<Integer>result =num.stream()
		.filter(n->n>20)
		.collect(Collectors.toList());
		System.out.println(result);
	}

}
