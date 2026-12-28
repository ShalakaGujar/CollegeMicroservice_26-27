package com.di.demo;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("petrol")
@Primary
public class PetrolEngine implements IEngine {
	public void start()
	{
		System.out.println("Petrol Engine Started!!!");
	}
}
