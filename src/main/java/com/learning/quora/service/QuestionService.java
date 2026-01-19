package com.learning.quora.service;

import com.learning.quora.dto.QuestionRequestDTO;
import com.learning.quora.dto.QuestionResponseDTO;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface QuestionService {
    public Mono<QuestionResponseDTO> createQuestion(QuestionRequestDTO question);

    public Flux<QuestionResponseDTO> searchQuestion(String searchTerm, int page, int size);

    public Flux<QuestionResponseDTO> getAllQuestions(String cursor, int size);

    Mono<QuestionResponseDTO> getQuestionById(String id);
}
