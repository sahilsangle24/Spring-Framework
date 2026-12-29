package com.nit;

import org.springframework.stereotype.Component;

@Component
public class Student {
	
	Student(){
		System.out.println("Constructor ");
	}

	
	public void work() {
		System.out.println("Student is working");
		
	}
}
