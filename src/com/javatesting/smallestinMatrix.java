package com.javatesting;

public class smallestinMatrix {

	public static void main(String[] args) {
		int arr[][] = { { 8, 9 }, { 2, 3 }, { 7, 5 } };
		int smallest = arr[0][0];
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 2; j++) {
				if (arr[i][j] < smallest) {
					smallest = arr[i][j];
				}
			}

		}
		System.out.println("Smallest number in the matrix is: " + smallest);
		System.out.println("--------------");

		int arr2[][] = { { 8, 9 }, { 2, 11 }, { 9, 5 } };
		int min = arr2[0][0];
		int maxofcol = arr2[0][0];
		int column = 0;
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 2; j++) {
				if (arr2[i][j] < min) {
					min = arr2[i][j];
					column = j;
				}
			}

		}
		System.out.println("Smallest number in the matrix is: " + min + " and it is in column: " + column);
		int k = 0;
		while (k < 3) {
				if (arr2[k][column] > maxofcol) {
					maxofcol = arr2[k][column];
				}
				k++;
			}
		System.out.println("Max number of the same column is: " + maxofcol);
	}

}
