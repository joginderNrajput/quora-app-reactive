package com.learning.quora.consumers;

import com.learning.quora.config.KafkaConfig;
import com.learning.quora.events.ViewCountEvent;
import com.learning.quora.repository.QuestionRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaEventConsumer {
    private final QuestionRepository questionRepository;

    public KafkaEventConsumer(QuestionRepository questionRepository){
        this.questionRepository = questionRepository;
    }

    @KafkaListener(
            topics = KafkaConfig.TOPIC_NAME,
            groupId = "view-count-consumer",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleViewCount(ViewCountEvent viewCountEvent){
        questionRepository.findById(viewCountEvent.getTargetId())
                .flatMap(question -> {
                    question.setViews(question.getViews() == null ? 0 : question.getViews()+1);
                    return questionRepository.save(question);
                })
                .subscribe(updatedQuestion -> {
                    System.out.println("View Count Incremented for question : " + updatedQuestion.getId());
                }, error -> {
                    System.out.println("Error in incrementing view count : " + error.getMessage());
                });
    }
}
