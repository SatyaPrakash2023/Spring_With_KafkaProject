package com.practice.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.Model.Course;
import com.practice.Service.KafkaProducerservice;

@RestController
@RequestMapping("/kafka")
public class KafkaProducercontroller {

    @Autowired
    private KafkaProducerservice kafkaProducerservice;

    @PostMapping("/publish")
    public ResponseEntity<String> publishMessage(@RequestBody   Course course) {
        kafkaProducerservice.sendMessage(course);
        return ResponseEntity.ok("Message published to Kafka topic successfully");
    }
}
