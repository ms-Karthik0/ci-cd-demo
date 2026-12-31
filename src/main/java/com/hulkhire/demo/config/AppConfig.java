package com.hulkhire.demo.config;

import java.util.Random;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.json.JsonMapper;

@Slf4j
@Configuration
public class AppConfig {
	 
	@Bean
	public Random createRandom1() {
		Random random = new Random();
		log.info("===>Created Random bean1: {}", random);
		return random;
	}

	
	@Bean
	//jackson mapper bean for json to java object mapping
	public JsonMapper createJsonMapper() {
		return new JsonMapper();
	}
}