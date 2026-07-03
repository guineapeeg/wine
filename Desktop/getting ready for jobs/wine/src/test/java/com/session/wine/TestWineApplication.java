package com.session.wine;

import org.springframework.boot.SpringApplication;

public class TestWineApplication {

	public static void main(String[] args) {
		SpringApplication.from(WineApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
