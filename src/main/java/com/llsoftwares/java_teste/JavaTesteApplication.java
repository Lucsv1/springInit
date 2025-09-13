package com.llsoftwares.java_teste;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Profile;

@SpringBootApplication
@Profile("dev")
public class JavaTesteApplication {

    public static void main(String[] args) {
        SpringApplication.run(JavaTesteApplication.class, args);
    }

}
