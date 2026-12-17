package com.streamapis;

//Stream API's ->map()
import java.util.Arrays;
import java.util.List;

public class Map1 {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(10, 20, 30, 40);
		num.stream().map(n -> n + 10).forEach(System.out::println);

	}

}
