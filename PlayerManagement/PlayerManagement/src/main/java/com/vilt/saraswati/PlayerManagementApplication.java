package com.vilt.saraswati;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
//import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.vilt.saraswati.client")
@EntityScan(basePackages = "com.vilt.saraswati.model")
@EnableJpaRepositories(basePackages = "com.vilt.saraswati.repository")
public class PlayerManagementApplication {
	public static void main(String[] args) {
		SpringApplication.run(PlayerManagementApplication.class, args);
	}
}
