package com.practice.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.practice.Model.Course;

@Service
public class KafkaProducerservice {

    @Autowired
    private KafkaTemplate<String, Course> kafkaTemplate;

    public String sendMessage(Course course) {
        kafkaTemplate.send("course-topic", course);
        return "Message sent to Kafka topic successfully";
    }
}
