package com.vehicle.Vehicle;

import org.springframework.beans.factory.annotation.Autowired;

public class ServiceCenter {
	@Autowired
	private Vehicle vehicle;
	
	private String serviceType;

public void setServiceType(String serviceType) {
	this.serviceType = serviceType;
}

public void performService(){
System.out.println("Vehicle Manufacturing & Service System");
vehicle.displayVehicleInfo();
System.out.println("Servicce Type : "+serviceType);

}}
