package com.di.demo;

import java.util.Locale;
import java.util.Map;

import org.springframework.stereotype.Component;
@Component
public class Car {
	
	private final IEngine engine;
	private final Map<String, IEngine> engines;
	
	// Constructor dependency
	public Car(IEngine en, Map<String, IEngine> engines)
	{
		this.engine = en;
		this.engines = engines;
	}
	void drive()
	{
		driveWith(engine);
	}
	void drive(String type)
	{
		if (type == null || type.isBlank()) {
			drive();
			return;
		}
		String key = type.trim().toLowerCase(Locale.ROOT);
		
		IEngine selected = engines.get(key);
		
		if (selected == null) {
			System.out.println("Unknown engine. Try hybrid or petrol.");
			return;
		}
		driveWith(selected);
	}
	void driveWith(IEngine engine)
	{
		engine.start();
		System.out.println("Driving the car!!!");
	}
}
