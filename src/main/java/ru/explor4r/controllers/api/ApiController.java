package ru.explor4r.controllers.api;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import ru.explor4r.dto.GalleryPictureDto;
import ru.explor4r.dto.PictureDto;
import ru.explor4r.dto.AlbumHomeDto;
import ru.explor4r.services.AlbumService;
import ru.explor4r.services.PictureService;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api")
public class ApiController {

    private final PictureService pictureService;
    private final AlbumService albumService;

    public ApiController(PictureService pictureService, AlbumService albumService) {
        this.pictureService = pictureService;
        this.albumService = albumService;
    }

    // === Статистика для главной страницы ===
    @GetMapping("/statistics")
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("picturesCount", pictureService.picturesCount());
        stats.put("middleEstimate", pictureService.middleEstimate());
        stats.put("mostLikedAlbum", albumService.mostLikedAlbum());
        stats.put("topFivePictures", pictureService.topFivePictures());
        return stats;
    }

    // === Альбомы с обложками ===
    @GetMapping("/albums/home")
    public List<List<AlbumHomeDto>> getAlbumsWithPictures() {
        return albumService.getAlbumsWithPictures();
    }

    // === Галерея с пагинацией ===
    @GetMapping("/albums/gallery/{albumName}")
    public Page<GalleryPictureDto> getPicturesByAlbum(
            @PathVariable String albumName,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "pictureName") String sortBy) {
        return albumService.showPictures(page, size, albumName, sortBy);
    }

    // === Поиск картин ===
    @GetMapping("/albums/gallery/{albumName}/search")
    public List<GalleryPictureDto> searchPictures(
            @PathVariable String albumName,
            @RequestParam String search) {
        return albumService.searchPictures(search, albumName);
    }

    // === Лайк/дизлайк ===
    @PostMapping("/albums/{albumName}/picture-like/{pictureName}")
    public Map<String, Object> toggleLike(
            @PathVariable String albumName,
            @PathVariable String pictureName,
            Principal principal) {
        String username = principal.getName();
        albumService.likePictureByUser(username, pictureName);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Лайк переключен");
        return response;
    }

    // === Отдельные эндпоинты для PictureService ===
    @GetMapping("/pictures/count")
    public Long getPicturesCount() {
        return pictureService.picturesCount();
    }

    @GetMapping("/pictures/middle-estimate")
    public Double getMiddleEstimate() {
        return pictureService.middleEstimate();
    }

    @GetMapping("/pictures/top-five")
    public List<PictureDto> getTopFivePictures() {
        return pictureService.topFivePictures();
    }

    @GetMapping("/albums/most-liked")
    public String getMostLikedAlbum() {
        return albumService.mostLikedAlbum();
    }
}