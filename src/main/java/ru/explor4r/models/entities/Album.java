package ru.explor4r.models.entities;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "albums")
public class Album extends BaseEntity {
    @Column(name = "album_name", nullable = false)
    private String albumName;

    // На стороне "одного" нужно иметь представление обо всех зависимых
    @OneToMany(mappedBy = "album", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    // Будет известно множество неупорядоченных зависимых элементов (картин)
    private Set<Picture> pictures = new HashSet<>();

    public Album() {}

    public String getAlbumName() { return albumName; }
    public void setAlbumName(String albumName) { this.albumName = albumName; }
    public Set<Picture> getPictures() { return pictures; }
    public void setPictures(Set<Picture> pictures) { this.pictures = pictures; }
}
