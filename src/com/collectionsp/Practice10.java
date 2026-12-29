package com.collectionsp;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

//Search for a particular element in an ArrayList.
public class Practice10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter which element you want :");
		int ele = sc.nextInt();
		boolean found = false;
		List<Integer> num = new ArrayList<>();
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		num.add(60);
		num.add(70);
		num.add(80);
		Iterator<Integer> itr = num.iterator();
		while (itr.hasNext()) {
			if (ele == itr.next()) {
				found = true;
			}
		}
		if(found) {
			System.out.println("found!!!!!!!");
		}else {
			System.out.println("not founddddd");
		}
		sc.close();

	}

}
