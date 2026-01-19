package com.learning.quora.models;

import lombok.Data;

@Data
public class QuestionElasticDocument {
    private String id ;
    private String title;
    private String content;
}
