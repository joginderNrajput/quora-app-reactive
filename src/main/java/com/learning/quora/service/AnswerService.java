package com.learning.quora.service;

import com.learning.quora.dto.AnswerRequestDTO;
import com.learning.quora.dto.AnswerResponseDTO;
import reactor.core.publisher.Mono;

public interface AnswerService {

    public Mono<AnswerResponseDTO> createAnswer(AnswerRequestDTO answerRequestDTO);

    public Mono<AnswerResponseDTO> getAnswerById(String id);
}
