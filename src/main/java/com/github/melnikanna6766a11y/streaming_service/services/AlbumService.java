package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.dto.AlbumRequest;
import com.github.melnikanna6766a11y.streaming_service.dto.AlbumResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.GenreDto;
import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.dto.TrackRequest;
import com.github.melnikanna6766a11y.streaming_service.entity.*;
import com.github.melnikanna6766a11y.streaming_service.exception.NoFoundIdException;
import com.github.melnikanna6766a11y.streaming_service.mappers.AlbumMapper;
import com.github.melnikanna6766a11y.streaming_service.repositories.*;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@AllArgsConstructor
public class AlbumService {
    private final AlbumsRepository albumsRepository;
    private final AlbumTypeRepository albumTypeRepository;
    private final TrackRepository trackRepository;
    private final AlbumMapper albumMapper;
    private final LabelRepository labelsRepository;
    private final ProfileRepository profileRepository;

    public AlbumResponse getAlbumById(long id) {
        return albumMapper.toAlbumResponse(albumsRepository.findById(id).orElseThrow(NoFoundIdException::new));
    }

    @Transactional
    public Long createAlbum(AlbumRequest album) {
        Album newAlbum = new Album();
        newAlbum.setAlbumName(album.albumName());
        newAlbum.setAlbumType(albumTypeRepository.findByType(album.albumType()).orElseThrow(NoFoundIdException::new));
        Set<Label> labels = new HashSet<>();
        for (String label: album.labels()) {
            labels.add(labelsRepository.findByLabelName(label).orElseThrow(NoFoundIdException::new));
        }
        newAlbum.setLabels(labels);
        newAlbum.setReleaseDate(album.releaseDate());
        return albumsRepository.save(newAlbum).getId();
    }

    @Transactional
    public long addTrackInAlbum(long id, long trackId, UserDetails userDetails) {
        Album album = albumsRepository.findById(id).orElseThrow(NoFoundIdException::new);
        Set<Track> tracks = album.getTracks();
        Track track = trackRepository.findById(trackId).orElseThrow(NoFoundIdException::new);
        if (track.getAuthor().equals(userDetails.getUsername())) {
            tracks.add(track);
            album.setTracks(tracks);
            Profile profile = profileRepository.findByUserName(userDetails.getUsername());
            profile.getAlbums().add(album);
            track.setAlbum(album);
            trackRepository.save(track);
            profileRepository.save(profile);
            return albumsRepository.save(album).getId();
        }
        return 0;
    }

    @Transactional
    public long editAlbum(long id, AlbumRequest albumRequest) {
        Album album = albumsRepository.findById(id).orElseThrow(NoFoundIdException::new);
        Album updatedAlbum = albumMapper.updateAlbum(albumRequest, album);
        if (albumRequest.albumType() != null) {
            updatedAlbum.setAlbumType(albumTypeRepository.findByType(albumRequest.albumType()).orElseThrow(NoFoundIdException::new));
        }
        if (albumRequest.labels() != null) {
            Set<Label> labels = new HashSet<>();
            for (String label : albumRequest.labels()) {
                labels.add(labelsRepository.findByLabelName(label).orElseThrow(NoFoundIdException::new));
            }
            updatedAlbum.setLabels(labels);
        }
        return albumsRepository.save(updatedAlbum).getId();
    }
}
