package ru.fastdelivery.usecase.config;

import java.math.BigDecimal;

public record CoordsPropsUseCase(
        BigDecimal latitudeMin,
        BigDecimal latitudeMax,
        BigDecimal longitudeMin,
        BigDecimal longitudeMax
) {
}
