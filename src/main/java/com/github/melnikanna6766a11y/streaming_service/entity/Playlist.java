package com.github.melnikanna6766a11y.streaming_service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Entity
@Table(name = "playlists")
@NoArgsConstructor
@Getter
@Setter
@NamedEntityGraphs({
        @NamedEntityGraph(
                name = "playlist-track",
                attributeNodes = {
                        @NamedAttributeNode("tracks")
                }
        )
})
public class Playlist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "playlist_name")
    private String playlistName;

    @ManyToMany(mappedBy = "playlists")
    private Set<Profile> users;

    @OneToMany(mappedBy = "playlist", fetch = FetchType.LAZY)
    private Set<TrackPlaylist> tracks;
}
