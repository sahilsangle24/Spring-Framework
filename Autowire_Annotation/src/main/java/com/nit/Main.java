package com.nit;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context =
            new ClassPathXmlApplicationContext("com/nit/applicationContext.xml");

        Student s = context.getBean("student", Student.class);
       // Address A = context.getBean("address", Address.class);

        //A.display();
        s.display();
    }
}