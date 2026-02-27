package ru.explor4r.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.explor4r.dto.MostLikedAlbumDto;
import ru.explor4r.models.entities.Album;

import java.util.List;

@Repository
public interface AlbumRepository extends JpaRepository<Album, String> {
    List<Album> findByPicturesIsNotEmpty();

    // Найти альбом с максимальным суммарным количеством лайков всех картин в альбоме
    @Query("SELECT new ru.explor4r.dto.MostLikedAlbumDto(a.albumName) " +
            "FROM Album a " +
            "LEFT JOIN a.pictures p " +
            "GROUP BY a " +
            "ORDER BY SUM(SIZE(p.estimates)) DESC")
    List<MostLikedAlbumDto> findMostLikedAlbum();
}
