package ru.explor4r.controllers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriUtils;
import ru.explor4r.dto.GalleryPictureDto;
import ru.explor4r.services.AlbumService;

import java.nio.charset.StandardCharsets;
import java.security.Principal;

@Slf4j
@Controller
@RequestMapping("/albums")
public class GalleryController {

    @Autowired
    private AlbumService albumService;

    @PostMapping("/{albumName}/picture-like/{pictureName}")
    public String likePicture(@PathVariable("albumName") String albumName,
                              @PathVariable("pictureName") String pictureName,
                              Principal principal) {
        String username = principal.getName();
        albumService.likePictureByUser(username, pictureName);

        // Явно кодируется название альбома для URL
        String encodedAlbumName = UriUtils.encodePath(albumName, StandardCharsets.UTF_8);

        return "redirect:/albums/gallery/" + encodedAlbumName;
    }

    @GetMapping("/gallery/{album-name}")
    public String showAlbum(@PathVariable("album-name") String albumName,
                            @RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "10") int size,
                            @RequestParam(defaultValue = "nothing") String sortBy,
                            @RequestParam(required = false) String search,
                            Model model) {
        log.info("Отображение картин альбома");

        model.addAttribute("currentAlbumName", albumName);
        if (search != null && !search.trim().isEmpty()) {
            model.addAttribute("pictureCollection", albumService.searchPictures(search, albumName));
            model.addAttribute("search", search);
        } else {
            Page<GalleryPictureDto> picturePage = albumService.showPictures(page, size, albumName, sortBy);

            model.addAttribute("pictureCollection", picturePage.getContent());
            model.addAttribute("currentPage", page);
            model.addAttribute("totalPages", picturePage.getTotalPages());
            model.addAttribute("totalItems", picturePage.getTotalElements());
            model.addAttribute("sortBy", sortBy);
        }

        return "gallery";
    }
}