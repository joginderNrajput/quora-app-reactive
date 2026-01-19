package com.learning.quora.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "questions")
public class Question {

    @Id
    private String id;

    @NotBlank(message="Title is required.")
    @Size(min = 10, max = 100, message="Title must be between the 10 and 100 characters.")
    private String title;

    @NotBlank(message="Content is required")
    @Size(min=10, max=1000, message = "Content must be between the 10 and 1000 characters.")
    private String content;

    private Integer views;

    @CreatedDate
    private LocalDate createdAt;

    @LastModifiedDate
    private LocalDate updatedAt;

    private String authorId;
}
