package com.vilt.saraswati;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableFeignClient
@SpringBootApplication
@EnableDiscoveryClient
public class SaraswatiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SaraswatiApplication.class, args);
    }
}
