package com.di.demo;


import org.springframework.stereotype.Component;

@Component("electric")
public class ElectricEngine implements IEngine{
	public void start()
	{
		System.out.println("Electric Engine Started!!!");
	}
}
