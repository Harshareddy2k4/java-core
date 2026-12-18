package com.streamapis;

import java.util.Arrays;
import java.util.List;

public class Reduce4 {

	public static void main(String[] args) {
		List<Integer> numbers =
                Arrays.asList(45, 12, 89, 34, 67);
		int result = numbers.stream().reduce(Integer.MAX_VALUE, (a,b)->a<b?a:b);
		System.out.println("Min Value :"+result);

	}

}
