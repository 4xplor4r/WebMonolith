package ru.explor4r.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.query.Param;
import ru.explor4r.dto.GalleryPictureDto;
import ru.explor4r.dto.PictureDto;
import ru.explor4r.models.entities.Picture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PictureRepository extends JpaRepository<Picture, String> {
    /* === Запросы в Estimates === */
    @Query("SELECT COUNT(e) > 0 FROM Picture p JOIN p.estimates e WHERE p.id = :pictureId AND e.id = :userId")
    boolean existsEstimate(@Param("userId") String userId, @Param("pictureId") String pictureId);

    @Modifying
    @Query(value = "DELETE FROM estimates WHERE user_id = :userId AND picture_id = :pictureId", nativeQuery = true)
    void deleteEstimate(@Param("userId") String userId, @Param("pictureId") String pictureId);

    @Modifying
    @Query(value = "INSERT INTO estimates (picture_id, user_id) VALUES (:pictureId, :userId)", nativeQuery = true)
    void addEstimate(@Param("userId") String userId, @Param("pictureId") String pictureId);

    /* === Запросы в Picture === */
    // Поиск по имени картины
    @Query("SELECT p FROM Picture p WHERE p.pictureName = :pictureName")
    Optional<Picture> findByPictureName(@Param("pictureName") String pictureName);

    // Вычислить количество картин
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
