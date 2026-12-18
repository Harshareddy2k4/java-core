package com.streamapis;

import java.util.Arrays;
import java.util.List;

public class Reduce3 {

	public static void main(String[] args) {
		List<Integer> numbers =
                Arrays.asList(45, 12, 89, 34, 67);
		int result = numbers.stream().reduce(Integer.MIN_VALUE, (a,b)->a>b?a:b);
		System.out.println("MAX Value :"+result);

	}

}
