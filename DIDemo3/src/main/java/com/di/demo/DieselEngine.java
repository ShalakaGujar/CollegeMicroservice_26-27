package com.di.demo;


import org.springframework.stereotype.Component;

@Component("diesel")
public class DieselEngine implements IEngine{
	public void start()
	{
		System.out.println("Diesel Engine Started!!!");
	}
}
