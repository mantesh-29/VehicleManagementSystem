package com.vehicle.Vehicle;

import org.springframework.stereotype.Component;

@Component
public class Tyre {
private String brand;
private double size;



public void setBrand(String brand) {
	this.brand = brand;
}

public void setSize(double size) {
	this.size = size;
}

public void showTyreDetails() {
	System.out.println(" Tyre Brand : "+this.brand);
	System.out.println(" Tyre Size : "+this.size);
}
}
