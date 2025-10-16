package com.klef;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class Lab5Application extends SpringBootServletInitializer{

	public static void main(String[] args) {
		SpringApplication.run(Lab5Application.class, args);
		System.out.println("Spring Boot is running");
	}

}
