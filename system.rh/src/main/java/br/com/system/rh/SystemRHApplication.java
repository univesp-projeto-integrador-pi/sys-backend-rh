package br.com.system.rh;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SystemRHApplication {

	private SystemRHApplication(){}

	static void main(String[] args) {
		SpringApplication.run(SystemRHApplication.class, args);
	}

}
