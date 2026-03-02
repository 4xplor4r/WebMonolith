package ru.explor4r.dto;

public class PictureDto {
    private String path;
    private String pictureName;
    private String albumId;
    private Long estimates;

    public PictureDto(String id, String pictureName, String albumId, Long estimates) {
        this.path = "/storage/" + id + ".jpg";
        this.pictureName = pictureName;
        this.albumId = albumId;
        this.estimates = estimates;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String id) {
        this.path = id;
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
