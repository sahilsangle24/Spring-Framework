package com.nit2;



import org.springframework.beans.factory.annotation.Autowired;

public class Robot {

    Chip chip;

    public Robot() {
        System.out.println("Robot class default constructor");
    }

    @Autowired(required =false)
    public Robot(Chip chip) {
        super();
        System.out.println("Robot class 1param chip object created!");
        this.chip = chip;
    }

    @Override
    public String toString() {
        return "Robot [chip=" + chip + "]";
    }
}
