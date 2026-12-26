package com.nit;

import org.springframework.beans.factory.annotation.Autowired;

public class Student {
	
	//@Autowired  // field injection
	private Address address;
	
	//@Autowired  // setter injection
	public void setAddress(Address address) {
		this.address = address;
	}
	
	//@Autowired   // constructor injection
	public void Student(Address address) {
		this.address = address;
	}
	
	  @Autowired
	    public void myMethod(Address address) {
	        this.address = address;
	    }
	
	public  void display() {
		System.out.println("Student Address: " + address);
	}

}
