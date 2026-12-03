package ru.fastdelivery.presentation.api.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

public record RouteCoordinate(
        @Schema(description = "Широта координаты", example = "55.446008")
        BigDecimal latitude,
        @Schema(description = "Долгота координаты", example = "65.339151")
        BigDecimal longitude
) {
}
