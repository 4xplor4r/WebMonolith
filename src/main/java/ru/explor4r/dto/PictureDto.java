package ru.explor4r.dto;

public class PictureDto {
    private String id;
    private String pictureName;
    private String albumId;
    private Long estimates;

    public PictureDto(String id, String pictureName, String albumId, Long estimates) {
        this.id = id;
        this.pictureName = pictureName;
        this.albumId = albumId;
        this.estimates = estimates;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPictureName() {
        return pictureName;
    }

    public void setPictureName(String pictureName) {
        this.pictureName = pictureName;
    }

    public Long getEstimates() {
        return estimates;
    }

    public void setEstimates(Long estimates) {
        this.estimates = estimates;
    }

    public String getAlbumId() {
        return albumId;
    }

    public void setAlbumId(String albumId) {
        this.albumId = albumId;
    }
}
