package com.gujreet.demo.model;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		ApplicationContext applicationContext =  SpringApplication.run(DemoApplication.class, args);
//		System.out.println("Hello World");
		Alien alien = applicationContext.getBean(Alien.class);
		alien.code();
	}
}
