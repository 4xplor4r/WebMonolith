package ru.explor4r.repositories;

import ru.explor4r.models.entities.Picture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PictureRepository extends JpaRepository<Picture, String> {
    @Query("SELECT COUNT(p.id) FROM Picture p")
    Long picturesCount();
}
