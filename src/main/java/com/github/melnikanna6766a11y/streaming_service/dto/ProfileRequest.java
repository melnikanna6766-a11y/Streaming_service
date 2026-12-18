package com.github.melnikanna6766a11y.streaming_service.dto;

public record ProfileRequest(
        String userName,
        String profilePhoto,
        String countryCode
) {
}