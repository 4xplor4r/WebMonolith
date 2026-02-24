package ru.explor4r.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.explor4r.models.entities.Album;

@Repository
public interface AlbumRepository extends JpaRepository<Album, String> {}
