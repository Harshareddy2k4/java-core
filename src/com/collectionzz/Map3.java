package com.collectionzz;

import java.util.LinkedHashMap;

public class Map3 {

	public static void main(String[] args) {
		LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

		map.put(103, "Kumar");
		map.put(101, "Harsha");
		map.put(102, "Rahul");
		map.put(102, "Puli");
		System.out.println(map);

	}

}
