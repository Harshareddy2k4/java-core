package com.lamdaexp;

//Functional Interface -> With String using isEqual method
import java.util.function.Predicate;

public class Predicate16 {

	public static void main(String[] args) {
		Predicate<String> p = Predicate.isEqual("LOVE ME AGAIN!!!!!!!!");
		System.out.println(p.test("LOVE ME AGAIN!!!!!!!!"));
		System.out.println(p.test("PILLA RAAAAAAAA!!!!!!!!"));
	}

}
