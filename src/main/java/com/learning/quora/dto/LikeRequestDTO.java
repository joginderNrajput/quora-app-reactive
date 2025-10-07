package com.learning.quora.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LikeRequestDTO {

    @NotBlank(message = "target Id is required")
    private String targetId;

    @NotBlank(message = "target type is required")
    private String targetType;

    @NotNull(message = "Should not null")
    private boolean isLike;
}
