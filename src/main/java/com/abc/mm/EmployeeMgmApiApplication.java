package com.abc.mm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class EmployeeMgmApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeeMgmApiApplication.class, args);
    }

}
