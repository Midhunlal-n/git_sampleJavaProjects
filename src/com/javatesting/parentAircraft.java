package com.javatesting;

public abstract class parentAircraft {

	public void engine() {
		System.out.println("Aircraft Engine - Follow guidelines");
	}

	public void fuel() {
		System.out.println("Aircraft Fuel - Use aviation fuel");
	}

	public abstract void color();
}
