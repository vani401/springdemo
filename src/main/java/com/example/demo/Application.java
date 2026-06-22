package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//enable auto configuration 
//annotation are used to avoid xml file
//spring object take only json objects only
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}

