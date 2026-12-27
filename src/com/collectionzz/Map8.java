package com.collectionzz;

import java.util.NavigableMap;
import java.util.TreeMap;

public class Map8 {

	public static void main(String[] args) {
		NavigableMap<Integer, String> map = new TreeMap<>();

		map.put(10, "Java");
		map.put(20, "Python");
		map.put(30, "SQL");
		map.put(40, "HTML");
		System.out.println(map.lowerKey(30));
		System.out.println(map.floorKey(30));
		System.out.println(map.higherKey(30));
		System.out.println(map.ceilingKey(30));

	}

}
