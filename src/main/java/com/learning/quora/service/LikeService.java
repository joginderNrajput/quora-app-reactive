package com.learning.quora.service;

import com.learning.quora.dto.LikeRequestDTO;
import com.learning.quora.dto.LikeResponseDTO;
import reactor.core.publisher.Mono;

public interface LikeService {

    Mono<LikeResponseDTO> createLike(LikeRequestDTO likeRequestDTO);

    Mono<LikeResponseDTO> countLikesByTargetTypeAndTargetId(String targetType, String targetId);

    Mono<LikeResponseDTO> countDislikesByTargetTypeAndTargetId(String targetType, String targetId);

    Mono<LikeResponseDTO> toggleLike(String targetId, String targetType, Boolean isLike);
}
