package com.javatesting;

public class overLoadingcls {
	public void getData(int a) {
		System.out.println("Integer data: " + a);
	}

	public void getData(String b) {
		System.out.println("String data: " + b);
	}

	public void getData(int a, int b) {
		System.out.println("Integer data: " + (a + b));
	}

	public static void main(String[] args) {
		overLoadingcls obj = new overLoadingcls();
		obj.getData(10);
		obj.getData("Hello");
		obj.getData(10, 20);
	}
}