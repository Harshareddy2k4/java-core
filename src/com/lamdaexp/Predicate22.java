package com.lamdaexp;

//Functional Interface -> built-in 3
import java.util.function.Supplier;

public class Predicate22 {

	public static void main(String[] args) {
		Supplier<Integer> s = () -> 100;
		Supplier<String> s1 = () -> "YELLIPOKE SHYAMALAAAA";
		System.out.println(s.get());
		System.out.println(s1.get());

	}

}
