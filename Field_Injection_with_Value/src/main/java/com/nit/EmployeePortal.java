package com.nit;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class EmployeePortal {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext("com.nit");

        Employee bean1 = context.getBean("ForAllEmployee", Employee.class);

        System.out.println(bean1);
        System.out.println("Increment Salary: " + bean1.getIncrementSalary());
    }
}