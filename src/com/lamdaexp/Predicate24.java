package com.lamdaexp;

//Built-in 3 ->otp generation
import java.util.Random;
import java.util.function.Supplier;

public class Predicate24 {

	public static void main(String[] args) {
		Supplier<Integer> s = () -> 1000 + new Random().nextInt(9000);
		System.out.println("OTP :" + s.get());

	}

}
