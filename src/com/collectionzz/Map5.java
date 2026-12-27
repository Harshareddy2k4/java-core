package com.collectionzz;

import java.util.TreeMap;

public class Map5 {

	public static void main(String[] args) {
		TreeMap<Integer, String> map = new TreeMap<>();

		map.put(103, "Kumar");
		map.put(101, "Harsha");
//	        map.put(null, null);
		map.put(102, "Rahul");

		System.out.println(map);

	}

}
