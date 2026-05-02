package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringIocCrudApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringIocCrudApplication.class, args);

		System.err.println("Application Is running");
	}

}
