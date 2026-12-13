package com.lamdaexp;

//Built-in ->using identity()
import java.util.function.Function;

public class Predicate21 {

	public static void main(String[] args) {
		Function<Integer, Integer> f = Function.identity();
		Function<String, String> f1 = Function.identity();
		System.out.println(f.apply(100));
		System.out.println(f1.apply("VARALEEEEEE!!!!!!!!!!!!"));

	}

}
