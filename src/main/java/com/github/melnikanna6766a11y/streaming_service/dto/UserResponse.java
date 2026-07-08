package com.github.melnikanna6766a11y.streaming_service.dto;

import java.util.List;

public record UserResponse(
        UserDto userDto,
        List<TrackDto> tracks) {
}
