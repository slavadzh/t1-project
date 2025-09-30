package org.example.accountprocessing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class AccountProcessingApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountProcessingApplication.class, args);
    }

}
