package com.lamdaexp;

//FUNCTIONAL INETRAFCE - Built-in 2
import java.util.function.Function;

public class Predicate17 {

	public static void main(String[] args) {
		Function<Integer, Integer> f = n -> n * n;
		System.out.println(f.apply(5));
		System.out.println(f.apply(69));
	}

}
