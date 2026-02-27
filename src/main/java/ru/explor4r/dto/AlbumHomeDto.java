package ru.explor4r.dto;

public class AlbumHomeDto {
    private String name;
    private String coverPath;  // здесь добавляем поле для обложки

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCoverPath() {
        return coverPath;
    }

    public void setCoverPath(String coverPath) {
        this.coverPath = coverPath;
    }
}

