package com.vehicle.Vehicle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
public static void main(String []args) {
	ApplicationContext context = new ClassPathXmlApplicationContext("SpringConfig.xml");
	ServiceCenter serviceCenter =(ServiceCenter) context.getBean("serviceCenter");
	
	serviceCenter.performService();
	((ClassPathXmlApplicationContext) context).close();
}
}
