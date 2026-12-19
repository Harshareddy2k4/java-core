package com.collectionzz;

import java.util.ArrayList;
import java.util.List;

public class List2 {

	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		list.add("Java");
		list.add("Python");
		list.add("SQL");
		list.add("Java");
		System.out.println(list);
		System.out.println(list.get(1));
		list.set(1, "Spring");
		list.remove("SQL");
		System.out.println(list.contains("Java"));
		System.out.println(list.size());
		System.out.println(list);

	}

}
