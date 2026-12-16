package com.streamapis;

//Stream API's ->distinct method()
import java.util.Arrays;
import java.util.List;

public class Distinct1 {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(10, 10, 20, 30, 40, 50, 60, 30);
		num.stream().distinct().forEach(System.out::println);

	}

}
