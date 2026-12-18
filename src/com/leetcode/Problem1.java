package com.leetcode;

import java.util.Scanner;

public class Problem1 {

	public static void main(String[] args) {
		int arr[] = { 2, 7, 11, 15 };
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the target element :");
		int a = sc.nextInt();
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==a) {
				System.out.println(i);
				sc.close();
				return;
			}
		}
		for (int i = 0; i < arr.length; i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]+arr[j]==a) {
					System.out.println(i +" "+j);
					sc.close();
					return;
				}
			}
		}
		System.out.println("No Possibility");
		sc.close();

	}

}
