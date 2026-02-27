package ru.explor4r.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import ru.explor4r.dto.GalleryPictureDto;
import ru.explor4r.dto.PictureDto;
import ru.explor4r.models.entities.Picture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PictureRepository extends JpaRepository<Picture, String> {
    @Query("SELECT COUNT(p.id) FROM Picture p")
    Long picturesCount();

    // Получить среднюю оценку (количество лайков на картину)
    @Query("SELECT AVG(SIZE(p.estimates)) FROM Picture p")
    Double findAverageEstimatesCount();

    // Топ 5 картин по количеству лайков
    @Query("SELECT new ru.explor4r.dto.PictureDto(p.id, p.pictureName, p.album.id, " +
        "(SELECT COUNT(e) FROM Picture pic JOIN pic.estimates e WHERE pic.id = p.id)) " +
        "FROM Picture p " +
        "ORDER BY (SELECT COUNT(e) FROM Picture pic JOIN pic.estimates e WHERE pic.id = p.id) DESC " +
        "LIMIT 5")
    List<PictureDto> fivePicturesByRating();

    // Все картины альбома
    @Query("SELECT new ru.explor4r.dto.GalleryPictureDto(p.pictureName, p.description, p.id, COUNT(e)) " +
            "FROM Picture p " +
            "LEFT JOIN p.estimates e " +
            "WHERE p.album.albumName = :albumName " +
            "GROUP BY p.id, p.pictureName, p.description")
    Page<GalleryPictureDto> findByAlbumName(@Param("albumName") String albumName, Pageable pageable);

    @Query("SELECT p FROM Picture p LEFT JOIN p.estimates e WHERE p.album.albumName = :albumName GROUP BY p ORDER BY COUNT(e) DESC")
    Page<Picture> findByAlbumNameOrderByEstimatesCountDesc(@Param("albumName") String albumName, Pageable pageable);
}
