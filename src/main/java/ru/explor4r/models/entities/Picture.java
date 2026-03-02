package ru.explor4r.models.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pictures")
public class Picture extends BaseEntity {
    @Column(name = "picture_name", nullable = false)
    private String pictureName;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    // Смежная таблица estimates.
    // Каждая запись о user = 1 оценка (лайк)
    // picture -> estimates <- users со связью M:M
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "estimates",
            joinColumns = @JoinColumn(name = "picture_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    // для Picture (владеющей стороны) приоритетнее иметь информацию об оценках,
    // чем для обратной стороны - User
    private List<User> estimates = new ArrayList<>();

    // на стороне "многих" достаточно знать принадлежность
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "album_id")
    private Album album;

    public Picture() {
    }

    public String getPictureId() {
        return id;
    }

    public String getPictureName() {
        return pictureName;
    }

    public void setPictureName(String pictureName) {
        this.pictureName = pictureName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<User> getEstimates() {
        return estimates;
    }

    public void setEstimates(List<User> estimates) {
        this.estimates = estimates;
    }

    public Album getAlbum() {
        return album;
    }

    public void setAlbum(Album album) {
        this.album = album;
    }
}
