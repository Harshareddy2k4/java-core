package com.gut;

public class NeighbourElement {

	public static void main(String[] args) {
		int[] a = { 5, 3, 20, 4, 1, 6 };
		if (a.length == 1) {
			System.out.print(a[0] + " ");
		} else {
			for (int i = 0; i < a.length; i++) {
				if (i == 0) {
					if (a[i] > a[i + 1]) {
						System.out.print(a[i] + " ");
					}
				} else if (i == a.length - 1) {
					if (a[i] > a[i - 1]) {
						System.out.print(a[i] + " ");
					}
				} else {
					if (i > 0 && i < a.length) {
						if (a[i] > a[i + 1] && a[i] > a[i - 1]) {
							System.out.print(a[i] + " ");
						}
					}
				}
			}

		}

	}

}
