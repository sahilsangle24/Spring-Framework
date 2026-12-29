package com.day24;

import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;


public class BankServerStartup {
	
	public void bankServerStartup() {
		System.out.println("Bank Server is starting up...");
		System.out.println("Security verify");
		System.out.println("Database connection ");
		
		try {
			Thread.sleep(3000);
		}catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("All set up done");		
		
	}

}
