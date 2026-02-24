package ru.explor4r.controllers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.explor4r.services.PictureService;

@Slf4j
@Controller
public class HomeController {

    private final PictureService pictureService;

    public HomeController(PictureService pictureService) {
        this.pictureService = pictureService;
    }

    @GetMapping("/")
    public String homePage(Model model) {

        // Возвращаем число картин
        log.info("Отображение количества картин.");
        model.addAttribute("picturesCount", pictureService.picturesCount());
        // Средняя оценка картины
        log.info("Отображение средгней оценки картин.");
        model.addAttribute("picturesCount", pictureService.picturesCount());
        // TODO: Самый залайканый альбом
        log.info("Отображение количества картин.");
        model.addAttribute("astimatesCount", 52);

        log.info("Отображение главной страницы.");
        return "index";
    }
}
