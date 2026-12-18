package com.github.melnikanna6766a11y.streaming_service.repositories;

import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
    @EntityGraph(value = "profile-role-country")
    public Profile findByUserName(String username);

    @EntityGraph(value = "Profile.following")
    public Set<Profile> findFollowingById(Long id);
}
