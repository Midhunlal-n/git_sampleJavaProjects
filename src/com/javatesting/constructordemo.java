package com.javatesting;

public class constructordemo {
	public constructordemo() {
		System.out.println("This is constructor");
	}

	public void display() {
		System.out.println("This is display method");
	}

	public static void main(String[] args) {
		constructordemo obj = new constructordemo();// Constructor will be called automatically
		obj.display();

	}

}
