package com.nit;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;

@Configuration
@ComponentScan(basePackages = "com.nit")
@PropertySource({
    "classpath:com/nit/LauncherData.properties",
    "classpath:com/nit/fuel.properties"
})
public class LauncherConfiguration {
	
	@Autowired
	private Environment environment;

	 static {
		 System.out.println("Laucher configuration class loaded!"); 
	 }
	 
	 public LauncherConfiguration() {
		System.out.println("Launcher configuration Object created!!");
	}
	 
	@Bean
	public Launcher launcher() {
		 Launcher launcher=new Launcher();
		  launcher.setLaunchArea(environment.getProperty("area"));
		  launcher.setLaunchSignal(Boolean.parseBoolean(
				   environment.getProperty("signal")));
		  launcher.setLaunchingCountdown(Integer.parseInt(
				  environment.getProperty("countdown")));
		 
		 return launcher;
	}
	
	@Bean
	public Fuel fuel() {

	    long capacity = Long.parseLong(
	            environment.getProperty("fuelCapacity"));

	    String type = environment.getProperty("fuelType");

	    return new Fuel(capacity, type);
	}
	

}
