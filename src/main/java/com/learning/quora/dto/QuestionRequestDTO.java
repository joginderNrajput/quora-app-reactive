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
public class QuestionRequestDTO {

    @NotBlank(message = "Title is required")
    @Size(min=10, max = 100, message = "Size should be between 10 and 100")
    private String title;

    @NotBlank(message = "Content is required")
    @Size(min=10, max = 1000, message = "Size should be between 10 and 1000")
    private String content;
}
