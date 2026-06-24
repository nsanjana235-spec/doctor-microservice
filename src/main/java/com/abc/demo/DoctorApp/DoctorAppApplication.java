package com.abc.demo.DoctorApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
@SpringBootApplication
@EnableDiscoveryClient
public class DoctorAppApplication  {

	public static void main(String[] args) {
		SpringApplication.run(DoctorAppApplication.class, args);
	}
    @LoadBalanced
	@Bean
	public RestTemplate template()
	{
	return new RestTemplate();	
	}
	//@Bean
	//public WebClient webClient()
	//{
	//	return WebClient.builder().build();
	//}

}
