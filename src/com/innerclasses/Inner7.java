package com.innerclasses;

//LOCAL INNER CLASS - Accessing out class non static variables
class LocalOuter {
	static int a = 10;

	void display() {
		class LoaclInner {
			void hello() {
				System.out.println("LOCAL METHOD CALLED ");
				System.out.println("VALUE OF A :" + a);
			}
		}
		LoaclInner l = new LoaclInner();
		l.hello();

	}
}

public class Inner7 {

	public static void main(String[] args) {
		LocalOuter out = new LocalOuter();
		out.display();

	}

}
