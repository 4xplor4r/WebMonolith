package ru.explor4r;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class ArtistsGalleryApplication {
	public static void main(String[] args) {
		log.info("Сайт находится по адресу: http://localhost:8228/api/albums/home");
		SpringApplication.run(ArtistsGalleryApplication.class, args);
	}
}
