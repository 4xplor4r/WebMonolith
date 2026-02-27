package ru.explor4r.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.explor4r.dto.AlbumHomeDto;
import ru.explor4r.dto.GalleryPictureDto;
import ru.explor4r.dto.MostLikedAlbumDto;
import ru.explor4r.models.entities.Album;
import ru.explor4r.models.entities.Picture;
import ru.explor4r.repositories.AlbumRepository;
import ru.explor4r.repositories.PictureRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Slf4j
@Service
@Transactional(readOnly = true)
public class AlbumServiceImpl implements AlbumService {
    private AlbumRepository albumRepository;
    private PictureRepository pictureRepository;

    public AlbumServiceImpl(AlbumRepository albumRepository, PictureRepository pictureRepository) {
        this.albumRepository = albumRepository;
        this.pictureRepository = pictureRepository;
    }

    @Override
    public String mostLikedAlbum() {
        List<MostLikedAlbumDto> albums = albumRepository.findMostLikedAlbum();
        if (albums != null && !albums.isEmpty()) {
            return albums.get(0).getAlbumName();
        }
        return null;
    }

    public Page<GalleryPictureDto> showPictures(int page, int size, String albumName, String sortBy) {

        Pageable pageable;
        if (sortBy.equals("pictureName")) {
            pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        } else {
            pageable = PageRequest.of(page, size);
        }
        return pictureRepository.findByAlbumName(albumName, pageable);
    }

    /*
     * Реализация выбора случайного относительного пути,
     * по средствам выбора случайного id картины, принадлежащей определенному альбому.
     * Для отображения кнопок со случайными картинками из альбомов
     * в качестве фонового изображения
     */

    @Override
    public List<List<AlbumHomeDto>> getAlbumsWithPictures() {

        List<List<AlbumHomeDto>> albums = new ArrayList<>();
        List<Album> albumsWithPictures = albumRepository.findByPicturesIsNotEmpty();
        for (int i = 0; i < albumsWithPictures.size(); i += 1) {
            System.out.println(albumsWithPictures.get(i));
        }

        int itemsPerRow = 3;
        int totalItems = albumsWithPictures.size();
        // Форматирование данных
        // for (Album a: albumRepository.findAllWithPictures())
        for (int i = 0; i < totalItems; i += itemsPerRow) {
            List<AlbumHomeDto> row = new ArrayList<>();
            for (int j = 0; j < itemsPerRow && (i + j) < totalItems; j++) {
                row.add(convertToDTO(albumsWithPictures.get(i + j)));
            }
            albums.add(row);
        }
        return albums;
    }

    // Поиск случайной картины для обложки
    private String determineRandomCoverPath(Album album) {
        Random rand = new Random();

        // TODO: использовать PictureDTO ?
        // set -> list -> list.get(randomIndex)
        Picture randomPicture = album.getPictures().stream().toList()
                .get(rand.nextInt(album.getPictures().size()));

        // TODO: StorageService или в application.properties. Не понятно как вывести в интерфейс или в логику
        return "/storage/" + randomPicture.getPictureId().toString() + ".jpg";
    }

    // DTO конвертер для album, т.к. нужно подобрать обложку
    // и отобразить USER-у только альбомы с картинами, а как следствие и с обложкой
    // TODO: заменить на ModelMapper в getAlbumsDto()
    private AlbumHomeDto convertToDTO(Album album) {
        AlbumHomeDto dto = new AlbumHomeDto();
        dto.setName(album.getAlbumName());
        dto.setCoverPath(determineRandomCoverPath(album));

        return dto;
    }
}
