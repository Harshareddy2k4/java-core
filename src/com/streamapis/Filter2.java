package com.streamapis;
//Stream Api's -> filter() 2

import java.util.Arrays;
import java.util.List;

public class Filter2 {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(10, 20, 30, 40, 33, 69);
		num.stream().filter(n -> n > 30).forEach(System.out::println);

	}

}
