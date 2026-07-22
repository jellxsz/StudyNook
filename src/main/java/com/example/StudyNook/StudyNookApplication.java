package com.example.StudyNook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class StudyNookApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudyNookApplication.class, args);
	}

}
