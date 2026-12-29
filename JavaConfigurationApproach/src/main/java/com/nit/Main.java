package com.nit;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        System.out.println("Main method");

        ApplicationContext context =
            new AnnotationConfigApplicationContext(Javaconfig.class);

        Student bean1 = context.getBean("student",Student.class);

        
    }
}