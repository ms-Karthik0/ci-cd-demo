package com.hulkhire.demo.service.impl;


import java.util.Random;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import org.springframework.web.context.WebApplicationContext;

import com.hulkhire.demo.service.DemoService;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.json.JsonMapper;
@Scope(WebApplicationContext.SCOPE_SESSION)
@Slf4j
@Service
public class DemoServiceImpl implements DemoService {
	private JsonMapper jsonMapper; 
    String uuidString=java.util.UUID.randomUUID().toString();
	private ApplicationContext applicationContext;
	public DemoServiceImpl(ApplicationContext applicationContext) {
		this.applicationContext = applicationContext;
		log.info("===========>DemoServiceImpl constructor called");
	}
	@Override
	public String process() {
		log.info("Processing demo request in service implementation:");
		// generate a UUID and return it as a response
		log.info("json to java object mapper: {}", jsonMapper);
		Random random = applicationContext.getBean("createRandom1", Random.class);
		int randomValue = random.nextInt(100);

		log.info("Generated random value: {}", randomValue);
		return uuidString +" RandomValue: " + randomValue;
	}

	
	@PostConstruct
	public void init() {
		log.info("===========>PostConstruct called for DemoServiceImpl");
	}
	@PreDestroy
	public void destroy() {
		log.info("===========>PreDestroy called for DemoServiceImpl");
	}
}
