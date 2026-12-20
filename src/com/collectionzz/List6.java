package com.collectionzz;

import java.util.Stack;

public class List6 {

	public static void main(String[] args) {
		Stack<Integer> numbers = new Stack<>();
		numbers.push(60);
		numbers.push(20);
		numbers.push(30);
		numbers.push(40);
		numbers.push(50);
		System.out.println(numbers);
		System.out.println(numbers.peek());
		System.out.println(numbers.pop());
		System.out.println(numbers);

	}

}
