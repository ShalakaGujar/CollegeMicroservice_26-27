package com.di.demo;

import org.springframework.stereotype.Component;
@Component
public class Car {
	
	private final IEngine engine;
	
	// Constructor dependency
	public Car(IEngine en)
	{
		this.engine = en;
	}
	void drive()
	{
		engine.start();
		System.out.println("Driving the car!!!");
	}
}
