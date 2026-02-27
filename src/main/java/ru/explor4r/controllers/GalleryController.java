package ru.explor4r.controllers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.explor4r.dto.GalleryPictureDto;
import ru.explor4r.services.AlbumService;

@Slf4j
@Controller
@RequestMapping("/albums")
public class GalleryController {

    @Autowired
    private AlbumService albumService;

    @GetMapping("/gallery/{album-name}")
    public String showAlbum(@PathVariable("album-name") String albumName,
                            @RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "10") int size,
                            @RequestParam(defaultValue = "nothing") String sortBy,
                            Model model) {
        log.info("Отображение картин альбома");

        Page<GalleryPictureDto> picturePage = albumService.showPictures(page, size, albumName, sortBy);

        model.addAttribute("currentAlbumName", albumName);
        model.addAttribute("pictureCollection", picturePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", picturePage.getTotalPages());
        model.addAttribute("totalItems", picturePage.getTotalElements());
        model.addAttribute("sortBy", sortBy);

        return "gallery";
    }
}