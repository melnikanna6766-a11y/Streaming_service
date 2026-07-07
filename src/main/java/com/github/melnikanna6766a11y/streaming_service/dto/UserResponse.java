package com.github.melnikanna6766a11y.streaming_service.dto;

import java.util.Set;

public record UserResponse(
        UserDto userDto,
        Set<TrackDto> tracks) {
}
