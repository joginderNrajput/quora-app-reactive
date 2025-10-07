package com.learning.quora.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnswerRequestDTO {

    @NotBlank(message = "content is required")
    @Size(min = 10, max = 1000, message = "message should be between the 10 to 1000 characters")
    private  String content;

    @NotBlank(message = "Question ID is required")
    private  String questionId;
}
