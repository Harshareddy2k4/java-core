package com.lamdaexp;

//Buitl-in 3 -> generating random number using random method
import java.util.Random;
import java.util.function.Supplier;

public class Predicate23 {

	public static void main(String[] args) {
		Supplier<Integer> s = () -> new Random().nextInt(100);
		System.out.println(s.get());

	}

}
