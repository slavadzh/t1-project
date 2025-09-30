package org.example.aspectservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class AspectServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AspectServiceApplication.class, args);
    }

}
