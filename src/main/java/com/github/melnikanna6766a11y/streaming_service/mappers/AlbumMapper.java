package com.github.melnikanna6766a11y.streaming_service.mappers;

import com.github.melnikanna6766a11y.streaming_service.dto.AlbumDto;
import com.github.melnikanna6766a11y.streaming_service.dto.AlbumResponse;
import com.github.melnikanna6766a11y.streaming_service.entity.Album;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.Set;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AlbumMapper {
    public AlbumDto toAlbumDto(Album album);

    public Set<AlbumDto> toAlbumsDtoSet(Set<Album> albums);

    @Mapping(target = "albumType", expression = "java(album.getAlbumType().getType())")
    public AlbumResponse toAlbumResponse(Album album);

}
