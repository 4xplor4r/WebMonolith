package ru.explor4r.controllers.api;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/storage")
public class StorageController {

    @GetMapping("/{filename}")
    public ResponseEntity<Resource> getImage(@PathVariable String filename) {
        try {
            // Путь к папке storage (используем абсолютный путь)
            String storagePath = "C:/Users/nsusc/WebCourseProject-Monolith/ArtistsGallery/storage/";

            // Очищаем имя файла от возможных попыток навигации по директориям
            String cleanFilename = filename.replaceAll("^.*[\\\\/]", "");

            Path filePath = Paths.get(storagePath).resolve(cleanFilename);
            Resource resource = new UrlResource(filePath.toUri());

            if (resource.exists() && resource.isReadable()) {
                // Определяем тип контента по расширению
                String contentType = "image/jpeg";
                if (cleanFilename.endsWith(".png")) {
                    contentType = "image/png";
                } else if (cleanFilename.endsWith(".gif")) {
                    contentType = "image/gif";
                } else if (cleanFilename.endsWith(".webp")) {
                    contentType = "image/webp";
                }

                return ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType(contentType))
                        .body(resource);
            } else {
                // Если картинка не найдена, пробуем вернуть default.jpg
                Path defaultPath = Paths.get(storagePath).resolve("default.jpg");
                Resource defaultResource = new UrlResource(defaultPath.toUri());
                if (defaultResource.exists() && defaultResource.isReadable()) {
                    return ResponseEntity.ok()
                            .contentType(MediaType.IMAGE_JPEG)
                            .body(defaultResource);
                }
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}