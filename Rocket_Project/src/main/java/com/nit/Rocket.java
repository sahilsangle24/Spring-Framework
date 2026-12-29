package com.nit;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Component
@PropertySource("classpath:com/nit/application.properties")
public class Rocket {

	 @Value("${rocketFuelCapacity}")
	 int rocketFuelCapacity;
	 @Value("${rocketCompanyName}")
	 String rocketCompanyName;
	 @Value("${rocketSignalOn}")
	 boolean rocketSignalOn;
	 
	 @Autowired
	 public Launcher launcher;
	 
	 @Autowired
	 private Fuel fuel;
	 
	 static {
		  System.out.println("Rocket class loaded!");
	 }
	 
	 public Rocket() {
		  System.out.println("Rocket class object created");
	 }
	 
	 
	 public void ignitie() {

		    int number = launcher.countDown();

		    if (number > 0 && fuel.getFuelCapacity() > 10000L) {

		        System.out.println("Sufficient fuel: " + fuel);

		        for (int i = 1; i <= number; i++) {

		            System.out.println("\u001B[33m" + "CountDown starts :" + i + "\u001B[0m");

		            try {
		                Thread.sleep(1000);
		            } catch (InterruptedException e) {
		                Thread.currentThread().interrupt();
		                return;
		            }
		        }

		        System.out.println("\u001B[34m" + "Rocket Launched!" + "\u001B[0m");

		    } else {

		        System.out.println("Rocket launch failed!");

		        if (number <= 0) {
		            System.out.println("Launcher validation failed!");
		        }

		        if (fuel.getFuelCapacity() <= 10000L) {
		            System.out.println("Insufficient fuel!");
		        }
		    }
		}
	 
	 
}

