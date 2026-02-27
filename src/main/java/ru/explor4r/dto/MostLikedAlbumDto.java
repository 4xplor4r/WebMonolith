package ru.explor4r.dto;

public class MostLikedAlbumDto {
    private String albumName;

    public MostLikedAlbumDto(String albumName) {
        this.albumName = albumName;
    }

    public String getAlbumName() {
        return albumName;
    }

    public void setAlbumName(String albumName) {
        this.albumName = albumName;
    }
}
