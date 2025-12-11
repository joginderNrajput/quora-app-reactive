package com.learning.quora.service.impl;

import com.learning.quora.adapter.QuestionAdapter;
import com.learning.quora.dto.QuestionRequestDTO;
import com.learning.quora.dto.QuestionResponseDTO;
import com.learning.quora.enums.TargetType;
import com.learning.quora.events.ViewCountEvent;
import com.learning.quora.models.Question;
import com.learning.quora.producers.KafkaEventProducer;
import com.learning.quora.repository.QuestionRepository;
import com.learning.quora.service.QuestionService;
import com.learning.quora.utils.CursorUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class QuestionServiceImpl implements QuestionService {
    private final QuestionRepository questionRepository;
    private final KafkaEventProducer kafkaEventProducer;

    public QuestionServiceImpl(QuestionRepository questionRepository, KafkaEventProducer kafkaEventProducer) {
        this.questionRepository = questionRepository;
        this.kafkaEventProducer = kafkaEventProducer;
    }

    @Override
    public Mono<QuestionResponseDTO> createQuestion(QuestionRequestDTO questionRequestDTO) {
        Question question = Question.builder()
                .title(questionRequestDTO.getTitle())
                .content(questionRequestDTO.getContent())
                .createdAt(LocalDate.now())
                .updatedAt(LocalDate.now())
                .build();

        return questionRepository.save(question).map(QuestionAdapter::toQuestionResponseDTO)
                .doOnSuccess(System.out::print)
                .doOnError(System.out::print);
    }

    @Override
    public Flux<QuestionResponseDTO> searchQuestion(String searchTerm, int page, int size) {
        return questionRepository
                .findByTitleOrContentRegex(searchTerm, PageRequest.of(page, size))
                .map(QuestionAdapter::toQuestionResponseDTO)
                .doOnError(Throwable::printStackTrace)
                .doOnComplete(() -> System.out.println("Completed Successfully."));
    }

    @Override
    public Flux<QuestionResponseDTO> getAllQuestions(String cursor, int size) {
        Pageable pageable = PageRequest.of(0, size);

        if (!CursorUtils.isValidCursor(cursor)) {
            return questionRepository.findTop10ByOrderByCreatedAtAsc()
                    .take(3)
                    .map(question -> (QuestionAdapter.toQuestionResponseDTO(question)))
                    .doOnError((error) -> System.out.println("Error fetching the Questions" + error))
                    .doOnComplete(() -> System.out.println("Successfully fetched the Questions"));
        } else {
            LocalDateTime cursorTimestamp = CursorUtils.parseCursor(cursor);
            return questionRepository.findByCreatedAtGreaterThanOrderByCreatedAtAsc(cursorTimestamp, pageable)
                    .map(QuestionAdapter::toQuestionResponseDTO)
                    .doOnError(error -> System.out.println("Error fetching the questions : " + error))
                    .doOnComplete(() -> System.out.println("Successfully fetched the Questions"));
        }
    }

    public Mono<QuestionResponseDTO> getQuestionById(String id) {
        return questionRepository.findById(id)
                .map(QuestionAdapter::toQuestionResponseDTO)
                .doOnError(error -> System.out.println("Error fetching question : " + error.getMessage()))
                .doOnSuccess(response -> {
                    System.out.println("Response : " + response);
                    ViewCountEvent viewCountEvent = new ViewCountEvent(id, TargetType.QUESTION, LocalDateTime.now());
                    kafkaEventProducer.publishViewCountEvent(viewCountEvent);
                });
    }

}
