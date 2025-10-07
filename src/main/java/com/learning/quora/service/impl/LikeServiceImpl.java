package com.learning.quora.service.impl;

import com.learning.quora.dto.LikeRequestDTO;
import com.learning.quora.dto.LikeResponseDTO;
import com.learning.quora.service.LikeService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class LikeServiceImpl implements LikeService {
    @Override
    public Mono<LikeResponseDTO> createLike(LikeRequestDTO likeRequestDTO) {
        return null;
    }

    @Override
    public Mono<LikeResponseDTO> countLikesByTargetTypeAndTargetId(String targetType, String targetId) {
        return null;
    }

    @Override
    public Mono<LikeResponseDTO> countDislikesByTargetTypeAndTargetId(String targetType, String targetId) {
        return null;
    }

    @Override
    public Mono<LikeResponseDTO> toggleLike(String targetId, String targetType, Boolean isLike) {
        return null;
    }
}
