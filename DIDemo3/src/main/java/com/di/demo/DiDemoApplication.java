package com.di.demo;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DiDemoApplication {

	public static void main(String[] args) {
	 //Configurable		
	 ApplicationContext	 context = 
				SpringApplication.run(DiDemoApplication.class, args);
		
		Car c = context.getBean(Car.class);
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.println("\nEnter Engine Type");
	        System.out.println("1) Petrol Engine");
	        System.out.println("2) Hybrid Engine");
	        System.out.println("3) Diesel Engine");
	        System.out.println("4) Electric Engine");
	        System.out.println("5) Default Engine");
	        System.out.println("6) Exit");
	        System.out.flush();	
	        
	        int ch = sc.nextInt();
	        String type="";
	        switch(ch)
	        {
	        	case 1:
	        		type="petrol";
	        		break;
	        	case 2:
	        		type="hybrid";
	        		break;
	        	case 3:
	        		type="diesel";
	        		break;
	        	case 4:
	        		type="electric";
	        		break;
	        	case 5:
	        		type="petrol";
	        		break;
	        	case 6:
	        		return;
	        	default:
	        		type="petrol";
	        }
	        //System.out.println("type : " + type);
	        c.drive(type);
	        
		}
	        //sc.close();
    }
}		
		
	



