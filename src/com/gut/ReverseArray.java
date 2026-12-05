package com.gut;

public class ReverseArray {

	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 5 };
		int first = 0;
		int last = a.length - 1;
		while (first < a.length / 2 && last >= 0) {
			int temp = a[last];
			a[last] = a[first];
			a[first] = temp;
			first++;
			last--;
		}
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + "\t");
		}
	}

}
