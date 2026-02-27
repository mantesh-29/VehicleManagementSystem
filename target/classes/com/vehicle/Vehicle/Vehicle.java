package com.vehicle.Vehicle;

import org.springframework.beans.factory.annotation.Autowired;

public class Vehicle {
private String vehicleName;
private Engine engine;
private Tyre tyre;

public Vehicle(Engine engine) {
	this.engine = engine;
}
@Autowired
public void setTyre(Tyre tyre) {
	this.tyre = tyre;
}
public void setVehicleName(String vehicleName) {
	this.vehicleName = vehicleName;
}

public void displayVehicleInfo() {
	System.out.println("Vehicle Name : "+this.vehicleName);
	engine.showEngineDetails();
	tyre.showTyreDetails();
}



}
