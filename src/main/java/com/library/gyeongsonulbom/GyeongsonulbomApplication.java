package com.library.gyeongsonulbom;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class GyeongsonulbomApplication {

    public static void main(String[] args) {
        SpringApplication.run(GyeongsonulbomApplication.class, args);
    }

}
