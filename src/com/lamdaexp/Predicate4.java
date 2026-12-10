package com.lamdaexp;

//LAMDA EXP - With Return type 
@FunctionalInterface
interface D {
	int show(int a, int b);
}

public class Predicate4 {

	public static void main(String[] args) {
		D obj = (a, b) -> {
			return a + b;
		};
		System.out.println("ADDITION OF TWO NUM :" + obj.show(36, 33));
	}
}
