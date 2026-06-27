package com.vinay.restaurent_ordering;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class RestaurentOrderingApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestaurentOrderingApplication.class, args);
	}

}
