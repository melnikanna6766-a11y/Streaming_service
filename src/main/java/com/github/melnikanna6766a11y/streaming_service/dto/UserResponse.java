package com.github.melnikanna6766a11y.streaming_service.dto;

import org.springframework.data.domain.Page;

import java.util.List;

public record UserResponse(
        UserDto userDto,
        Page<TrackDto> tracks) {
}
