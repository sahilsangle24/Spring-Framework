package com.nit;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class EmployeePortal {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext(
                        "com/nit/application-context.xml");

        Employee bean1 =
                context.getBean("ForAllEmployee", Employee.class);

        System.out.println(bean1.getIncrementSalary());
        System.out.println(bean1);
    }
}