package com.learning.quora.events;

import com.learning.quora.enums.TargetType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ViewCountEvent {
    private String targetId;
    private TargetType targetType;
    private LocalDateTime timestamp;
}
