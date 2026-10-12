package com.gut;

public class Checkingarraysorted {

	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 9 };
		boolean flag = true;
		for (int i = 0; i < a.length - 1; i++) {
			if (a[i] > a[i + 1]) {
				flag = false;
				break;
			}
		}
		if (flag) {
			System.out.println("IT IS IN ASCENDING ORDER");
		} else {
			System.out.println("IT IS NOT IN ASCENDING ORDER");
		}
	}

}
