package com.github.melnikanna6766a11y.streaming_service.repositories;

import com.github.melnikanna6766a11y.streaming_service.entity.Album;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlbumsRepository extends JpaRepository<Album, Long> {

}
