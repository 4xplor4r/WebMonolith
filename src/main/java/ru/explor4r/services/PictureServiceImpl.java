package ru.explor4r.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.explor4r.repositories.PictureRepository;

@Slf4j
@Service
@Transactional(readOnly = true)
public class PictureServiceImpl implements PictureService {
    private PictureRepository pictureRepository;

    public PictureServiceImpl(PictureRepository pictureRepository) {
        this.pictureRepository = pictureRepository;
    }

    @Override
    public Long picturesCount() {
        return pictureRepository.picturesCount();
    }
}
