package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.dto.AlbumDto;
import com.github.melnikanna6766a11y.streaming_service.dto.GeneratePlaylistResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.PlaylistDto;
import com.github.melnikanna6766a11y.streaming_service.dto.ProfileDto;
import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.entity.Album;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.repositories.CriteriaProfileRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.ProfileRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

@Service
public class RecommendationService {
    private final CriteriaProfileRepository criteriaProfileRepository;
    private final RoleRepository roleRepository;

    public RecommendationService(CriteriaProfileRepository criteriaProfileRepository, RoleRepository roleRepository) {
        this.criteriaProfileRepository = criteriaProfileRepository;
        this.roleRepository = roleRepository;
    }

    @Transactional
    public Set<PlaylistDto> getPlaylistsByArtists(long id) {
        List<Profile> followings =  criteriaProfileRepository.findFollowingArtistByProfile(id, roleRepository.findById(3L).orElseThrow()).stream().toList();
        Random random = new Random();
        Set<PlaylistDto> playlistDtos = new HashSet<>();
        int count = Math.min(followings.size(), 5);
        while (playlistDtos.size() < count) {
            Profile artist = followings.get(random.nextInt(followings.size()));
            PlaylistDto playlist = new PlaylistDto(artist.getUserName() + " mix", id, "byArtist");
            playlistDtos.add(playlist);
        }
        return playlistDtos;
    }

    public Set<PlaylistDto> getPlaylistsByGenres(long id) {

    }

    @Transactional
    public Set<AlbumDto> getAlbums(long id) {
        List<Profile> followings =  criteriaProfileRepository.findFollowingArtistByProfile(id, roleRepository.findById(3L).orElseThrow()).stream().toList();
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

    public GeneratePlaylistResponse generatePlaylist(String type, PlaylistDto playlist, String userName) {

        Set<TrackDto> tracks = new HashSet<>();
        GeneratePlaylistResponse generatePlaylistResponse = new GeneratePlaylistResponse(playlist.playlistName(), );
        return null;
    }
}
