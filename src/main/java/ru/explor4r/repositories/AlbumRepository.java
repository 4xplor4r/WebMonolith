package ru.explor4r.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.explor4r.dto.GalleryPictureDto;
import ru.explor4r.dto.MostLikedAlbumDto;
import ru.explor4r.models.entities.Album;

import java.util.Arrays;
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

    @Query("SELECT new ru.explor4r.dto.GalleryPictureDto(p.pictureName, p.description, p.id, COUNT(e)) " +
            "FROM Picture p " +
            "LEFT JOIN p.estimates e " +
            "WHERE p.album.albumName = :albumName AND (" +
            "LOWER(p.pictureName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(p.description) LIKE LOWER(CONCAT('%', :searchTerm, '%'))) " +
            "GROUP BY p.id, p.pictureName, p.description")
    List<GalleryPictureDto> searchByNameOrDescription(@Param("searchTerm") String searchTerm,
                                                      @Param("albumName") String albumName);
}
