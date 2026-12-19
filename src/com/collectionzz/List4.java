package com.collectionzz;

import java.util.LinkedList;

public class List4 {

	public static void main(String[] args) {
		LinkedList<String> list = new LinkedList<>();

		list.add("Java");
		list.add("Python");
		list.add("SQL");
		list.addFirst("HTML");
		list.addLast("CSS");
		System.out.println(list);
		list.removeFirst();
		System.out.println(list);

	}

}
