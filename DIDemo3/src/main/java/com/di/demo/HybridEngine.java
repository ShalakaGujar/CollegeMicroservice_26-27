package com.di.demo;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("hybrid")
public class HybridEngine implements IEngine{
	public void start()
	{
		System.out.println("Hybrid Engine Started!!!");
	}
}
