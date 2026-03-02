package com.example.placeorder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class PlaceOrderApiApplication {
  public static void main(String[] args) {
    SpringApplication.run(PlaceOrderApiApplication.class, args);
  }
}
