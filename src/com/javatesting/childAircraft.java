package com.javatesting;

public class childAircraft extends parentAircraft {

	public static void main(String[] args) {
		childAircraft aircraft = new childAircraft();
		aircraft.engine();
		aircraft.fuel();
		aircraft.color();

	}

	@Override
	public void color() {
		System.out.println("Aircraft Color - White");

	}

}
