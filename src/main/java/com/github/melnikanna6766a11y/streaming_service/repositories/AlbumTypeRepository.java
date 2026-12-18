package com.github.melnikanna6766a11y.streaming_service.repositories;

import com.github.melnikanna6766a11y.streaming_service.entity.AlbumType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AlbumTypeRepository extends JpaRepository<AlbumType, Long> {
    public Optional<AlbumType> findByType(String type);
}
