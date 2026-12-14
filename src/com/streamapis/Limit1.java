package com.streamapis;

//Stream API's -> Limit()
import java.util.Arrays;
import java.util.List;

public class Limit1 {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(10, 20, 33, 45, 64, 66, 69);
		num.stream().limit(3).forEach(System.out::println);

	}

}
