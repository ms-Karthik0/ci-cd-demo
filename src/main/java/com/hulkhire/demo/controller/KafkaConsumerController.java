package com.hulkhire.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/kafka")
public class KafkaConsumerController {

	// private static final int MAX_MESSAGES = 100;

	// private final Deque<String> receivedMessages = new ArrayDeque<>(MAX_MESSAGES);

	// @KafkaListener(topics = "${kafka.topic:quickstart-events}")
	// public void consume(String message) {
	// 	synchronized (receivedMessages) {
	// 		if (receivedMessages.size() == MAX_MESSAGES) {
	// 			receivedMessages.removeFirst();
	// 		}
	// 		receivedMessages.addLast(message);
	// 	}
	// 	log.info("Kafka message received: {}", message);
	// }

	// @GetMapping("/receive")
	// public List<String> receive() {
	// 	synchronized (receivedMessages) {
	// 		return new ArrayList<>(receivedMessages);
	// 	}
	// }
}
