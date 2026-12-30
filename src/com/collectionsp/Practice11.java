package com.collectionsp;

import java.util.ArrayList;
import java.util.List;

//Reverse an ArrayList without using Collections.reverse().
public class Practice11 {

	public static void main(String[] args) {
		List<Integer> num = new ArrayList<>();
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		num.add(60);
		num.add(70);
		num.add(80);
		for(int i= num.size()-1;i>=0;i--) {
			System.out.println(num.get(i));
		}
		

	}

}
