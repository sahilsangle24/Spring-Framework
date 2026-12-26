package com.nit2;



import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context =
            new ClassPathXmlApplicationContext("com/nit2/application-context.xml");

        Robot robot = context.getBean("robot", Robot.class);

        System.out.println(robot);
    }
}
