package com.hulkhire.demo.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hulkhire.demo.service.DemoService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class DemoController {

	private ApplicationContext applicationContext;
	

	public DemoController(ApplicationContext applicationContext) {
		this.applicationContext = applicationContext;
	}

	@GetMapping("/demo")
	public String demo() {
		log.info("===>Received demo request");
		System.out.println("===>print for logging");

		log.trace("===>Trace for logging");
		log.debug("===>Debug for logging");
		log.info("===>Info for logging");
		log.warn("===>Warn for logging");
		log.error("===>Error for logging");


		DemoService demoService = applicationContext.getBean("demoServiceImpl",DemoService.class);

		String response = demoService.process();
		log.info("===>Sending demo response: {}", response);
		return response;
	}

	
}
