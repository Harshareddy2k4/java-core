package com.lamdaexp;

//Built-in 4 -> using andThen()
import java.util.function.Consumer;

public class Predicate27 {

	public static void main(String[] args) {
		Consumer<String> c = name -> System.out.println("EMITOO IVALA " + name);
		Consumer<String> c1 = _-> System.out.println("AAKASHAM ANCHU THAAKUTHUNNA 😘");
		c.andThen(c1).accept("OCHINATTU VINTHAGA 😘");
	}

}
