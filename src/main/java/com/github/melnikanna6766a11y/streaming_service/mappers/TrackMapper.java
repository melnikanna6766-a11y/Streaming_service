package com.github.melnikanna6766a11y.streaming_service.mappers;

import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.entity.Track;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TrackMapper {
    public TrackDto toTrackDto(Track track);
    public List<TrackDto> toTrackDtoList(List<Track> tracks);
}
