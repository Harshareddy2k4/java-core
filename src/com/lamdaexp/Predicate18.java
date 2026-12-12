package com.lamdaexp;

//Bulit-in 2 ->using multiple different parameters
import java.util.function.Function;

public class Predicate18 {

	public static void main(String[] args) {
		Function<String, Integer> f = n -> n.length();
		System.out.println(f.apply("java"));
		System.out.println(f.apply("PORAMBOKU!!!!!!!"));
	}

}
