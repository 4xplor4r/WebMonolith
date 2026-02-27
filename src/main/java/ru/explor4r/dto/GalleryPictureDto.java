package ru.explor4r.dto;

public class GalleryPictureDto {
        private String pictureName;
        private String description;
        private String path;
        private Long estimateCount;

    // Конструкторы
    public GalleryPictureDto() {}

    public GalleryPictureDto(String name, String description, String id, Long estimateCount) {
        this.pictureName = name;
        this.description = description;
        this.path = "/storage/" + id + ".jpg";
        this.estimateCount = estimateCount;
    }

    // Геттеры и сеттеры
    public String getPictureName() {
        return pictureName;
    }

    public void setPictureName(String name) {
        this.pictureName = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public Long getEstimateCount() {
        return estimateCount;
    }

    public void setEstimateCount(Long estimateCount) {
        this.estimateCount = estimateCount;
    }
}