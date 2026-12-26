package com.nit2;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("mystudent")
@Scope("prototype")
public class Student {

    public void display() {
        System.out.println("Hello Student");
    }
}
