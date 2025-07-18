package com.example.coursep.kafka;

import io.lettuce.core.dynamic.annotation.CommandNaming;
import org.springframework.kafka.annotation.KafkaListener;

@CommandNaming
public class DeactiveLessonListener {
    @KafkaListener(topics = "deactive_lessons", groupId = "coursep-group")
    public void listen(String message) {
        System.out.println("📥 Kafka Listener received: " + message);
    }
}
