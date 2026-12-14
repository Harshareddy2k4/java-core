package com.streamapis;
//Stream Api's -> filter()
import java.util.Arrays;
import java.util.List;

public class Filter1 {

	public static void main(String[] args) {
		List<Integer>num = Arrays.asList(10,20,30,40,33,69);
		num.stream().filter(n -> n % 2 == 0)
		.forEach(System.out::println);

	}

}
