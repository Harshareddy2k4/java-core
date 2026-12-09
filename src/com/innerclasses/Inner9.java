package com.innerclasses;
//Anonymous Inner Class
class Inner9 {
	void display() {
		System.out.println("Outer class");
	}

	void hello() {
		System.out.println("Original hello");
	}

	public static void main(String[] args) {
		Inner9 a = new Inner9() {
			@Override
			void hello() {
				System.out.println("Anonymous Inner Class");
			}
		};
		a.display();
		a.hello();

	}

}
