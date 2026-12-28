package com.di.demo;

import org.springframework.stereotype.Component;
@Component
public class Car {
	//private final PetrolEngine engine;
	private final HybridEngine engine;
	
	// Constructor dependency
	public Car(HybridEngine en)
	{
		this.engine = en;
	}
	void drive()
	{
		engine.start();
		System.out.println("Driving the car!!!");
	}
}
