package com.lb.msapigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class MsapigatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsapigatewayApplication.class, args);
	}

}
