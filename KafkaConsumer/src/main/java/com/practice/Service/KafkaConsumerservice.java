package com.practice.Service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.practice.Model.Course;

import lombok.Getter;

@Service
@Getter
public class KafkaConsumerservice {

    private String message;

    @KafkaListener(topics = "course-topic", groupId = "course-group")
    public void fetchMessage(Course course) {
        System.out.println("==================================");
    System.out.println("Listener invoked");
    System.out.println(course);
    System.out.println("==================================");
        message="Received message: " + course;
        System.out.println(message);
    }

    public String getMessage() {
        return message;
    }

}
