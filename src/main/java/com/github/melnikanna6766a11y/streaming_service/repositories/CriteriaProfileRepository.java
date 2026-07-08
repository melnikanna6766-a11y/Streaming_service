package com.github.melnikanna6766a11y.streaming_service.repositories;

import com.github.melnikanna6766a11y.streaming_service.entity.Album;
import com.github.melnikanna6766a11y.streaming_service.entity.Genre;
import com.github.melnikanna6766a11y.streaming_service.entity.Playlist;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.entity.Role;
import com.github.melnikanna6766a11y.streaming_service.entity.Track;
import jakarta.persistence.EntityGraph;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Subgraph;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Root;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Component
@AllArgsConstructor
public class CriteriaProfileRepository {
    private final EntityManager entityManager;

    @Transactional
    public Set<Profile> findFollowingArtistByProfile(long id, Role role) {
        EntityGraph<?> entityGraph = entityManager.createEntityGraph(Profile.class);
        entityGraph.addAttributeNode("following");
        entityGraph.addAttributeNode("role");
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Profile> profileCriteriaQuery = criteriaBuilder.createQuery(Profile.class);
        Root<Profile> profileRoot = profileCriteriaQuery.from(Profile.class);
        Join<Profile, Profile> profileJoin = profileRoot.join("following");
        profileCriteriaQuery
                .select(profileRoot)
                .where(profileRoot.get("id").equalTo(id), profileJoin.get("role").equalTo(role));
        TypedQuery<Profile> typedQuery = entityManager.createQuery(profileCriteriaQuery).setHint("jakarta.persistence.loadgraph", entityGraph);
        Profile profile = typedQuery.getSingleResult();
        return profile.getFollowing();
    }

    @Transactional
    public List<Genre> findGenresForProfile(long id) {
        EntityGraph<?> entityGraph = entityManager.createEntityGraph(Profile.class);
        Subgraph<Playlist> playlistSubgraph = entityGraph.addSubgraph("playlists");
        playlistSubgraph.addSubgraph("tracks").addAttributeNode("genres");
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Genre> criteriaQuery = criteriaBuilder.createQuery(Genre.class);
        Root<Profile> profileRoot = criteriaQuery.from(Profile.class);
        Join<Profile, Playlist> profilePlaylistJoin = profileRoot.join("playlists");
        Join<Playlist, Track> playlistTrackJoin = profilePlaylistJoin.join("tracks");
        Join<Track, Genre> trackGenreJoin = playlistTrackJoin.join("genre");
        criteriaQuery
                .select(trackGenreJoin)
                .where(criteriaBuilder.equal(profileRoot.get("id"), id))
                .groupBy(trackGenreJoin.get("id"))
                .groupBy((Expression<?>) criteriaBuilder.desc(criteriaBuilder.count(trackGenreJoin)));
        TypedQuery<Genre> typedQuery = entityManager.createQuery(criteriaQuery).setHint("jakarta.persistence.loadgraph", entityGraph);
        return typedQuery.setMaxResults(5).getResultList();
    }
}
