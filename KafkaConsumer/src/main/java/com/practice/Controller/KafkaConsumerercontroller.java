package com.practice.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.practice.Service.KafkaConsumerservice;

@RestController
@RequestMapping("/kafka")
public class KafkaConsumerercontroller {

    @Autowired
    private KafkaConsumerservice kafkaConsumerservice;

    @GetMapping("/getCourses")
    public ResponseEntity<String> getCourses() {
        // Implementation for fetching messages from Kafka topic
        String message = kafkaConsumerservice.getMessage(); // Assuming you want to fetch the last received message
        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}
