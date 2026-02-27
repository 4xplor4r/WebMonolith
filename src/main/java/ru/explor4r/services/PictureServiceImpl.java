package ru.explor4r.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.explor4r.dto.PictureDto;
import ru.explor4r.repositories.PictureRepository;

import java.util.List;
import java.util.stream.Collectors;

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

    @Override
    public double middleEstimate() {
        Double average = pictureRepository.findAverageEstimatesCount();
        return average != null ? average : 0.0;
    }

    @Override
    public List<PictureDto> topFivePictures() {
        return pictureRepository.fivePicturesByRating();
    }
}
