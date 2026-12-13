package com.lamdaexp;

//Bulit-in 2 -> using andThen()
import java.util.function.Function;

public class Predicate19 {

	public static void main(String[] args) {
		Function<Integer, Integer> f = n -> n * 4;
		Function<Integer, Integer> f1 = n -> n + 69;
		Function<Integer, Integer> f2 = f.andThen(f1);

		System.out.println(f2.apply(4));
		System.out.println(f2.apply(69));

	}

}
