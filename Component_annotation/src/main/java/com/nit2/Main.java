package com.nit2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context =
            new AnnotationConfigApplicationContext("com.nit2");

        Student student = context.getBean("mystudent",Student.class);

        student.display();
        
        Student s1 = context.getBean(Student.class);
        Student s2 = context.getBean(Student.class);
        
        System.out.println(s1==s2);
    }
}
