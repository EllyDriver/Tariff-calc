package ru.fastdelivery.presentation.api.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record RouteCoordinate(
        @Schema(description = "Широта координаты", example = "55.446008")
        @NotNull(message = "Coordinate's latitude cannot be null!")
        BigDecimal latitude,
        @Schema(description = "Долгота координаты", example = "65.339151")
        @NotNull(message = "Coordinate's longitude cannot be null!")
        BigDecimal longitude
) {
}
