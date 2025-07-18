package com.example.coursep.scheduler;

import com.example.coursep.entity.Lesson;
import com.example.coursep.kafka.DeactiveLessonProducer;
import com.example.coursep.repository.LessonRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class LessonScheduler {
    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private DeactiveLessonProducer producer;

    @Scheduled(fixedRate = 3600000)
    public void sendDeactiveLessonsToKafka() {
        List<Lesson> deactiveLessons = lessonRepository.findByActiveFalse();
        if (!deactiveLessons.isEmpty()) {
            System.out.println("Scheduler found " + deactiveLessons.size() + " deactive lessons.");
            for (Lesson lesson : deactiveLessons) {
                producer.sendDeactiveLesson(lesson);
            }
        } else {
            System.out.println("Scheduler: No deactive lessons found.");
        }
    }
}
