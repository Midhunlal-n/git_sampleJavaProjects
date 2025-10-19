package com.javatesting;

public class trafficInterface implements centralTraffic {

	public static void main(String[] args) {
		centralTraffic traffic = new trafficInterface();
		traffic.redLight();
		traffic.greenLight();
		traffic.yellowLight();

	}

	@Override
	public void redLight() {
		System.out.println("Red Light - Stop");

	}

	@Override
	public void greenLight() {
		System.out.println("Green Light - Go");

	}

	@Override
	public void yellowLight() {
		System.out.println("Yellow Light - Caution");

	}

}
