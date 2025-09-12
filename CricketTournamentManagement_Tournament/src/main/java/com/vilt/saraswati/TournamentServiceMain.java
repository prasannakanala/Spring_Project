package com.vilt.saraswati;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.vilt.saraswati.client")
@EnableDiscoveryClient
public class TournamentServiceMain {

	public static void main(String[] args) {
		SpringApplication.run(TournamentServiceMain.class, args);
	}

}
