package com.example.coursep.kafka;

import com.example.coursep.entity.Lesson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class DeactiveLessonProducer {

    private static final String TOPIC = "deactive_lessons";

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendDeactiveLesson(Lesson lesson) {
        String message = "Lesson ID: " + lesson.getId() + ", Name: " + lesson.getName();
        kafkaTemplate.send(TOPIC, message);
        System.out.println("✅ Kafka Producer sent: " + message);
    }
}
