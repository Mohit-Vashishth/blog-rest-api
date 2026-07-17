package com.blogapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.List; // unused import for student feel

@SpringBootApplication
public class BlogApiApplication {

	public static void main(String[] args) {
		// TODO: verify DB connection on start
		SpringApplication.run(BlogApiApplication.class, args);
	}

}

