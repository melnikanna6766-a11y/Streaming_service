package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.dto.AlbumDto;
import com.github.melnikanna6766a11y.streaming_service.dto.GeneratePlaylistResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.PlaylistDto;
import com.github.melnikanna6766a11y.streaming_service.dto.ProfileDto;
import com.github.melnikanna6766a11y.streaming_service.dto.RecommendationPageResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.entity.Album;
import com.github.melnikanna6766a11y.streaming_service.entity.Genre;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.entity.Track;
import com.github.melnikanna6766a11y.streaming_service.exception.NoFoundIdException;
import com.github.melnikanna6766a11y.streaming_service.mappers.PlaylistMapper;
import com.github.melnikanna6766a11y.streaming_service.mappers.TrackMapper;
import com.github.melnikanna6766a11y.streaming_service.repositories.CriteriaProfileRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.GenresRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.ProfileRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.RoleRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.TrackRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

@Service
@AllArgsConstructor
public class RecommendationService {
    private final CriteriaProfileRepository criteriaProfileRepository;
    private final RoleRepository roleRepository;
    private final ProfileRepository profileRepository;
    private final PlaylistMapper playlistMapper;
    private final TrackRepository trackRepository;
    public final GenresRepository genresRepository;
    public final TrackMapper trackMapper;

    public RecommendationPageResponse getRecommendation(UserDetails userDetails) {
        Profile profile = profileRepository.findByUserName(userDetails.getUsername());
        return new RecommendationPageResponse(
                playlistMapper.toProfilePlaylistDto(profile.getPlaylists()),
                this.getPlaylistsByArtists(profile.getId()),
                this.getPlaylistsByGenres(profile.getId()),
                this.getAlbums(profile.getId())
        );
    }

    @Transactional
    public Set<PlaylistDto> getPlaylistsByArtists(long id) {
        List<Profile> followings =  criteriaProfileRepository
                .findFollowingArtistByProfile(id, roleRepository.findById(3L).orElseThrow(NoFoundIdException::new))
                .stream()
                .toList();
        Random random = new Random();
        Set<PlaylistDto> playlistDtos = new HashSet<>();
        int count = Math.min(followings.size(), 5);
        while (playlistDtos.size() < count) {
            Profile artist = followings.get(random.nextInt(followings.size()));
            PlaylistDto playlist = new PlaylistDto(artist.getUserName(), id, "byArtist");
            playlistDtos.add(playlist);
        }
        return playlistDtos;
    }

    public List<PlaylistDto> getPlaylistsByGenres(long id) {
        List<Genre> genres = criteriaProfileRepository.findGenresForProfile(id);
        List<PlaylistDto> playlistDtos = new ArrayList<>();
        for (Genre genre: genres) {
            PlaylistDto playlistDto = new PlaylistDto(genre.getGenre(), id, "byGenre");
            playlistDtos.add(playlistDto);
        }
        return playlistDtos;
    }

    @Transactional
    public Set<AlbumDto> getAlbums(long id) {
        List<Profile> followings =  criteriaProfileRepository
                .findFollowingArtistByProfile(id, roleRepository.findById(3L).orElseThrow(NoFoundIdException::new))
                .stream()
                .toList();
        Random random = new Random();
        Set<AlbumDto> albums = new HashSet<>();
        int count = Math.min(followings.size(), 5);
        while (albums.size() < count) {
            Profile artist = followings.get(random.nextInt(followings.size()));
            if (artist.getAlbums() != null) {
                Album album = artist.getAlbums().stream().toList().get(random.nextInt(artist.getAlbums().size()));
                Set<ProfileDto> profileDtos = new HashSet<>();
                for (Profile profile : album.getArtists()) {
                    profileDtos.add(new ProfileDto(profile.getId(), profile.getUserName(), profile.getProfilePhoto()));
                }
                AlbumDto albumDto = new AlbumDto(album.getId(), album.getAlbumName(), profileDtos);
                albums.add(albumDto);
            }
        }
        return albums;
    }

    public GeneratePlaylistResponse generatePlaylist(String type, PlaylistDto playlist) {
        Set<TrackDto> trackDtoSet = new HashSet<>();
        List<Track> tracks;
        if (type.equals("byArtist")) {
           tracks = trackRepository.findTracksByArtist(playlist.playlistName());
        } else {
           tracks = trackRepository.findTracksByGenres(genresRepository.findByGenre(playlist.playlistName()).orElseThrow(NoFoundIdException::new));
        }
        Random random = new Random();
        int count = Math.min(tracks.size(), 50);
        while(trackDtoSet.size() < count) {
            Track track = tracks.get(random.nextInt(tracks.size()));
            trackDtoSet.add(trackMapper.toTrackDto(track));
        }
        return new GeneratePlaylistResponse(playlist.playlistName(), trackDtoSet);
    }
}
