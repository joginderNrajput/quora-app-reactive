package com.learning.quora.service.impl;

import com.learning.quora.dto.AnswerRequestDTO;
import com.learning.quora.dto.AnswerResponseDTO;
import com.learning.quora.service.AnswerService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class AnswerServiceImpl implements AnswerService {
    @Override
    public Mono<AnswerResponseDTO> createAnswer(AnswerRequestDTO answerRequestDTO) {
        return null;
    }

    @Override
    public Mono<AnswerResponseDTO> getAnswerById(String id) {
        return null;
    }
}
