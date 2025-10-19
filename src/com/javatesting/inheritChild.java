package com.javatesting;

public class inheritChild extends inheritParent {
	public void color() {
		System.out.println("Aircraft color - "+color);
	}

	public static void main(String[] args) {
		inheritChild aircraft = new inheritChild();
		aircraft.gear();
		aircraft.speed();
		aircraft.brakes();
		aircraft.color();

	}

}
