package com.hulkhire.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/admin")
public class AdminController {

	@GetMapping
	public String welcome() {
		log.info("===>Received admin request");
		return "Welcome to Spring Boot app";
	}
}
