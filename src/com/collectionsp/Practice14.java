package com.collectionsp;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Practice14 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number you want :");
		int lar = sc.nextInt();
		List<Integer> num = new ArrayList<>();
		num.add(10);
		num.add(69);
		num.add(30);
		num.add(40);
		num.add(50);
		num.add(60);
		num.add(70);
		num.add(80);
		num.sort(null);
		for (int i = 0; i < num.size(); i++) {
			if (i == num.size()-lar) {
				System.out.println(num.get(i));
			}
		}
		sc.close();
	}

}
