package com.hulkhire.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

	// private final KafkaService kafkaService;

	// public KafkaController(KafkaService kafkaService) {
	// 	this.kafkaService = kafkaService;
	// }

	// @PostMapping("/send")
	// public ResponseEntity<String> send(@RequestBody Object message) {
	// 	return ResponseEntity.ok(kafkaService.sendMessage(message));
	// }
}
