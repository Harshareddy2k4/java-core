package com.lamdaexp;

//LAMDA EXP - passing single parameter
@FunctionalInterface
interface B {
	void show(int a);
}

public class Prediacte2 {

	public static void main(String[] args) {
		B obj = (a) -> {
			System.out.println("VALUE OF A :" + a);
		};
		obj.show(100);
	}

}
