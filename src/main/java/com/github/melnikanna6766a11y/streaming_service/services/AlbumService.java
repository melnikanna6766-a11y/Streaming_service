package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.dto.AlbumRequest;
import com.github.melnikanna6766a11y.streaming_service.dto.AlbumResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.GenreDto;
import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.entity.Album;
import com.github.melnikanna6766a11y.streaming_service.entity.Genre;
import com.github.melnikanna6766a11y.streaming_service.entity.Label;
import com.github.melnikanna6766a11y.streaming_service.entity.Track;
import com.github.melnikanna6766a11y.streaming_service.exception.NoFoundIdException;
import com.github.melnikanna6766a11y.streaming_service.mappers.AlbumMapper;
import com.github.melnikanna6766a11y.streaming_service.repositories.AlbumTypeRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.AlbumsRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.GenresRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.LabelRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@AllArgsConstructor
public class AlbumService {
    private final AlbumsRepository albumsRepository;
    private final AlbumTypeRepository albumTypeRepository;
    private final GenresRepository genresRepository;
    private final AlbumMapper albumMapper;
    private final LabelRepository labelsRepository;

    public AlbumResponse getAlbumById(long id) {
        return albumMapper.toAlbumResponse(albumsRepository.findById(id).orElseThrow(NoFoundIdException::new));
    }

    @Transactional
    public String createAlbum(AlbumRequest album) {
        Album newAlbum = new Album();
        newAlbum.setAlbumName(album.albumName());
        newAlbum.setAlbumType(albumTypeRepository.findByType(album.albumType()).orElseThrow(NoFoundIdException::new));
        Set<Label> labels = new HashSet<>();
        for (String label: album.labels()) {
            labels.add(labelsRepository.findByLabelName(label).orElseThrow(NoFoundIdException::new));
        }
        newAlbum.setLabels(labels);
        newAlbum.setReleaseDate(album.releaseDate());
        return albumsRepository.save(newAlbum).getAlbumName();
    }

    public void addTrackInAlbum(TrackDto trackDto,long id) {
        Album album = albumsRepository.findById(id).orElseThrow(NoFoundIdException::new);
        Track track = new Track();
        Set<Genre> genres = new HashSet<>();
        track.setTrackName(trackDto.trackName());
        track.setTrack(trackDto.track());
        for (GenreDto genre: trackDto.genres()){
            genres.add(genresRepository.findById(genre.id()).orElseThrow(NoFoundIdException::new));
        }
        track.setGenres(genres);
        album.getTracks().add(track);
        albumsRepository.save(album);
    }
}
