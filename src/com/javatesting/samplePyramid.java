package com.javatesting;

public class samplePyramid {

	public static void main(String[] args) {
		int num1 = 1;
		int num2 = 1;
		int inloop = 0;

		for (int i = 0; i < 4; i++) {
			for (int j = 1; j <= (4 - i); j++) {
				System.out.print(num1 + " ");
				num1++;
			}
			System.out.println();
		}

		System.out.println("--------------");

		for (int i = 1; i <= 4; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(num2 + " ");
				num2++;
			}
			System.out.println();
		}

		System.out.println("--------------");

		for (int i = 1; i <= 3; i++) {
			int oloop = 3;
			for (int j = 0; j < i; j++) {
				int num3 = oloop + inloop;
				System.out.print(num3 + " ");
				inloop = inloop + 3;
			}
			System.out.println();
		}

		System.out.println("--------------");
		System.out.println("ARRAY-------");
		int arr[][] = { { 1, 2 }, { 2, 3 }, { 4, 5 } };
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 2; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}

	}

}
