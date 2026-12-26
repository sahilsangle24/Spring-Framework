package com.nit;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Student {

    private int id;
    private String name;

    public static void main(String[] args) {

        Student s = new Student();
        
        
       

        s.setId(101);
        s.setName("Sahil");

        System.out.println(s.getId());
        System.out.println(s.getName());
    }
}
