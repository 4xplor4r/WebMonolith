package ru.explor4r.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.explor4r.repositories.AlbumRepository;

@Slf4j
@Service
@Transactional(readOnly = true)
public class AlbumServiceImpl implements AlbumService {
    private AlbumRepository albumRepository;

    public AlbumServiceImpl(AlbumRepository albumRepository) {
        this.albumRepository = albumRepository;
    }
}
