package com.spring.simpleTaskManager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.spring.simpleTaskManager")
public class SimpleTaskManagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SimpleTaskManagerApplication.class, args);
		System.out.println("===your application has been booted ===");
	}

}
