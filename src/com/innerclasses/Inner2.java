package com.innerclasses;

//non static 
class NonOuter2 {

	class NonInner2 {
		int a = 10;
	}

	NonInner2 in1 = new NonInner2();

	void hello() {
		System.out.println("VALUE OF A :" + in1.a);
	}
}

public class Inner2 {

	public static void main(String[] args) {
		NonOuter2 n = new NonOuter2();
		n.hello();
	}

}
