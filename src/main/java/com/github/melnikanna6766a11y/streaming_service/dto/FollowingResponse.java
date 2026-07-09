package com.github.melnikanna6766a11y.streaming_service.dto;

import jakarta.persistence.Column;

public record FollowingResponse(
        long id,
        String userName,
        String profilePhoto) {
}
