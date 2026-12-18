package com.streamapis;

import java.util.Arrays;
import java.util.List;

public class Reduce2 {

	public static void main(String[] args) {
		List<Integer> multi = Arrays.asList(1,2,3,4);
		int result = multi.stream().reduce(1, (a,b)->a*b);
		System.out.println(result);

	}

}
