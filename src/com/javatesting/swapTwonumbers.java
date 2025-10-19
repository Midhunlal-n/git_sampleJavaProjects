package com.javatesting;

public class swapTwonumbers {

	public static void main(String[] args) {
		int a = 4;
		int b = 7;
		System.out.println("Before swapping: a= " + a + " b= " + b);

		int temp = a;
		a = b;
		b = temp;
		System.out.println("After swapping: a= " + a + " b= " + b);
		System.out.println("--------------");

		System.out.println("Without using third variable");
		int x = 8;
		int y = 3;
		System.out.println("Before swapping: x= " + x + " y= " + y);
		x = x + y; // x now becomes 11
		y = x - y; // y becomes 8
		x = x - y; // x becomes 3
		System.out.println("After swapping: x= " + x + " y= " + y);

	}

}
