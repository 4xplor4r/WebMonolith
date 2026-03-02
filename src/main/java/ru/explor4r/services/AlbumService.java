package ru.explor4r.services;

import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import ru.explor4r.dto.AlbumHomeDto;
import ru.explor4r.dto.GalleryPictureDto;

import java.util.List;

public interface AlbumService {
    Page<GalleryPictureDto> showPictures(int page, int size, String albumName, String sortBy);

    String mostLikedAlbum();

    public List<List<AlbumHomeDto>> getAlbumsWithPictures();

    void likePictureByUser(String username, String pictureName);

    List<GalleryPictureDto> searchPictures(String searchTerm, String albumName);
}
