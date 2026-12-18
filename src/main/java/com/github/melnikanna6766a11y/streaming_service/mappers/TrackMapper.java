package com.github.melnikanna6766a11y.streaming_service.mappers;

import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.entity.Track;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.springframework.data.domain.Page;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TrackMapper {
    public TrackDto toTrackDto(Track track);
    default Page<TrackDto> toTrackDtoLPage(Page<Track> tracks){
        return tracks.map(this::toTrackDto);
    }
}
