package com.javatesting;

import java.util.ArrayList;

public class duplicateCount {

	public static void main(String[] args) {
		int arr[] = { 2, 4, 5, 4, 2, 8, 5, 2 };
		ArrayList<Integer> list = new ArrayList<Integer>();

		for (int i = 0; i < arr.length; i++) {
			int count = 0;
			if (!list.contains(arr[i])) {
				list.add(arr[i]);
				count++;
				for (int j = i + 1; j < arr.length; j++) {
					if (arr[i] == arr[j]) {
						count++;
					}
				}
				System.out.println(arr[i] + " is repeated " + count + " times");
			}

		}

	}

}
