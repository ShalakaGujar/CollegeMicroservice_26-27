package com.di.demo;


import org.springframework.stereotype.Component;

@Component
public class PetrolEngine implements IEngine {
	public void start()
	{
		System.out.println("Petrol Engine Started!!!");
	}
}
