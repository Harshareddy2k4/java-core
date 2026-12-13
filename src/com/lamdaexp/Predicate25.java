package com.lamdaexp;

//Functional Interface -> Built-in 4
import java.util.function.Consumer;

public class Predicate25 {

	public static void main(String[] args) {
		Consumer<Integer> c = n -> System.out.println(n * n);
		Consumer<String> c1 = n -> System.out.println(n);
		c.accept(69);
		c1.accept("MANASAAAAAAAAAA!!!!!!!!!!!!!!");

	}

}
