package com.klu.fsad.Autowired;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private String course = "Java Spring";

    public void display() {
        System.out.println("Course: " + course);
    }
}