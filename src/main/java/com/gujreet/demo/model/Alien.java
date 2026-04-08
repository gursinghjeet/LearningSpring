package com.gujreet.demo.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Alien {

    @Autowired
    @Qualifier("desktop")
    Computer computer;

    public void code(){
        computer.compile();
    }
}
