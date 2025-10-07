package com.learning.quora.controller;

import com.learning.quora.dto.QuestionRequestDTO;
import com.learning.quora.dto.QuestionResponseDTO;
import com.learning.quora.service.QuestionService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService){
        this.questionService = questionService;
    }

    @PostMapping
    public Mono<QuestionResponseDTO> createQuestion(@RequestBody QuestionRequestDTO questionRequestDTO){
        return questionService.createQuestion(questionRequestDTO);
    }

    @GetMapping("/search")
    public Flux<QuestionResponseDTO> searchQuestions(@RequestParam String query,
                                                     @RequestParam(defaultValue = "0") int page,
                                                     @RequestParam(defaultValue = "10") int size
                                                     ){
        return questionService.searchQuestion(query, page, size);
    }

    @GetMapping()
    public Flux<QuestionResponseDTO> getAllQuestions(@RequestParam(required = false) String cursor, @RequestParam(required = false, defaultValue = "10") int size){
            return questionService.getAllQuestions(cursor, size)
                    .doOnError(error -> System.out.println("Error fetching all questions " + error))
                    .doOnComplete(() -> System.out.println("Successfully fetched all the questions"));
    }
}
