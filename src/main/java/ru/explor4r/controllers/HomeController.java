package ru.explor4r.controllers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.explor4r.services.AlbumService;
import ru.explor4r.services.PictureService;

@Slf4j
@Controller
public class HomeController {

    private final PictureService pictureService;
    private final AlbumService albumService;

    public HomeController(PictureService pictureService, AlbumService albumService) {
        this.pictureService = pictureService;
        this.albumService = albumService;
    }

    @GetMapping("/")
    public String homePage(Model model) {

        // Возвращаем число картин
        log.info("Отображение количества картин.");
        model.addAttribute("picturesCount", pictureService.picturesCount());
        // Средняя оценка картины
        log.info("Отображение средней оценки картин.");
        model.addAttribute("picturesMiddleEstimate", pictureService.middleEstimate());
        // Самый залайканый альбом
        log.info("Отображение самого залайканного альбома.");
        model.addAttribute("estimatesCount", albumService.mostLikedAlbum());

        // Топ 5 картин
        model.addAttribute("topFivePictures", pictureService.topFivePictures());

        // Альбомы
        log.info("Отображение списка альбомов.");
        model.addAttribute("albumsList2D", albumService.getAlbumsWithPictures());

        log.info("Отображение главной страницы.");
        return "index";
    }
}
