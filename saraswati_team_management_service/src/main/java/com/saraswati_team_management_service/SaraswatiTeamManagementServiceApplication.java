package com.saraswati_team_management_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
//@EnableFeignClients(basePackages = "com.VILT.saraswathi.client")

public class SaraswatiTeamManagementServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SaraswatiTeamManagementServiceApplication.class, args);
	}

}
