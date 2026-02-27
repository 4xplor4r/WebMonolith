package ru.explor4r.services;

import ru.explor4r.dto.PictureDto;
import java.util.List;

public interface PictureService {
    // Подсчет всех картин
    Long picturesCount();

    // Получить среднюю оценку (количество лайков на картину)
    double middleEstimate();

    // Топ 5 картин по оценкам
    List<PictureDto> topFivePictures();
}
