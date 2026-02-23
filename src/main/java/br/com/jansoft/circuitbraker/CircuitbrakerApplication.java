package br.com.jansoft.circuitbraker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.resilience.annotation.EnableResilientMethods;

@SpringBootApplication
@EnableResilientMethods
public class CircuitbrakerApplication {
	public static void main(String[] args) {
		SpringApplication.run(CircuitbrakerApplication.class, args);
	}
}