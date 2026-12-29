package com.nit;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Javaconfig {
	
	@Bean
	
	public Student student() {
		return new Student();
	}
	

}
