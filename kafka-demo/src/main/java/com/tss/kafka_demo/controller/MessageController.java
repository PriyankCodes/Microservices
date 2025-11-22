package com.tss.kafka_demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tss.kafka_demo.kafka.KafkaProducer;

@RestController
@RequestMapping("/api/kafka")
public class MessageController {

	private KafkaProducer producer;

	public MessageController(KafkaProducer producer) {
		super();
		this.producer = producer;
	}
	
	@GetMapping("/message")
	public ResponseEntity<String> publish(@RequestParam String message){
		producer.sendMessage(message);
		return ResponseEntity.ok("Message Published -----------> "+message);
	}
	
}
