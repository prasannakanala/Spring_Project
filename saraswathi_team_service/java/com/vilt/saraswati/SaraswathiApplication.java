package com.vilt.saraswati;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
//@EnableFeignClients(basePackages = "com.VILT.saraswathi.client")
public class SaraswathiApplication {
    public static void main(String[] args) {
        SpringApplication.run(SaraswathiApplication.class, args);
    }
}
