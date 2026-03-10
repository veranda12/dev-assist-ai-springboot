package com.one.devassists_ai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

@EnableRetry
@SpringBootApplication
public class DevassistsAiApplication {

	public static void main(String[] args) {
		SpringApplication.run(DevassistsAiApplication.class, args);
	}

}
