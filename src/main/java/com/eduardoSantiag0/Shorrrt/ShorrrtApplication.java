package com.eduardoSantiag0.Shorrrt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class ShorrrtApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShorrrtApplication.class, args);
	}

}
