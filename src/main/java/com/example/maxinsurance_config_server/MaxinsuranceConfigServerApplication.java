package com.example.maxinsurance_config_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class MaxinsuranceConfigServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MaxinsuranceConfigServerApplication.class, args);
	}

}
