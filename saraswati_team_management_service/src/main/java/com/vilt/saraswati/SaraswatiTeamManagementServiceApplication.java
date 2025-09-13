package com.vilt.saraswati;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = "com.vilt.saraswati")
@EnableDiscoveryClient
@EnableFeignClients
public class SaraswatiTeamManagementServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SaraswatiTeamManagementServiceApplication.class, args);
	}

}
