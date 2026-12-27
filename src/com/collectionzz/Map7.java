package com.collectionzz;

import java.util.SortedMap;
import java.util.TreeMap;

public class Map7 {

	public static void main(String[] args) {
		SortedMap<Integer, String> map = new TreeMap<>();

		map.put(30, "Java");
		map.put(10, "Python");
		map.put(20, "SQL");

		System.out.println(map);

	}

}
