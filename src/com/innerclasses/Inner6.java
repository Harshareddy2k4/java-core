package com.innerclasses;

//Nested Static Inner Class 3..........
class StaticOuter3 {
	int a = 10;

	static class StaticInner3 {
		int b;

		StaticInner3(int a) {
			b = a;
			System.out.println("IN CONSTRUCTOR :" + a);
		}

		void hello() {
			System.out.println("METHOD VALUE :" + b);
		}
	}
}

public class Inner6 {

	public static void main(String[] args) {
		StaticOuter3 st3 = new StaticOuter3();
		StaticOuter3.StaticInner3 stot3 = new StaticOuter3.StaticInner3(st3.a);
		stot3.hello();

	}

}
