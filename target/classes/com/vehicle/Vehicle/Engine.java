package com.vehicle.Vehicle;

public class Engine {
	private String engineType;
	private int horsePower;
	public Engine(String engineType, int horsePower) {
		super();
		this.engineType = engineType;
		this.horsePower = horsePower;
	}
	
	public void showEngineDetails() {
		System.out.println("Engine Type : "+this.engineType);
		System.out.println("Horse Power : "+this.horsePower);
	}
}
