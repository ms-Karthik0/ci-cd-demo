package com.hulkhire.demo.service.impl;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import com.hulkhire.demo.service.KafkaService;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.json.JsonMapper;

@Slf4j
@Service
public class KafkaServiceImpl implements KafkaService {

	private final KafkaTemplate<String, String> kafkaTemplate;
	private final JsonMapper jsonMapper;
	private final String topic;

	public KafkaServiceImpl(KafkaTemplate<String, String> kafkaTemplate, JsonMapper jsonMapper,
			@Value("${kafka.topic:quickstart-events}") String topic) {
		this.kafkaTemplate = kafkaTemplate;
		this.jsonMapper = jsonMapper;
		this.topic = topic;
	}

	@Override
	public String sendMessage(Object message) {
		String jsonMessage;
		try {
			jsonMessage = jsonMapper.writeValueAsString(message);
		} catch (JacksonException exception) {
			throw new IllegalArgumentException("Message must be valid JSON", exception);
		}

		log.info("Sending Kafka message to topic '{}': {}", topic, jsonMessage);

		try {
			SendResult<String, String> result =
					kafkaTemplate.send(topic, jsonMessage).get(10, TimeUnit.SECONDS);
			log.info("Kafka message sent to topic '{}' at offset {}", topic, result.getRecordMetadata().offset());
			return "Message sent to Kafka topic " + topic;
		} catch (InterruptedException exception) {
			Thread.currentThread().interrupt();
			throw new IllegalStateException("Kafka send interrupted", exception);
		} catch (ExecutionException exception) {
			throw new IllegalStateException("Failed to send message to Kafka", exception);
		} catch (TimeoutException exception) {
			throw new IllegalStateException("Kafka send timed out", exception);
		}
	}
}
