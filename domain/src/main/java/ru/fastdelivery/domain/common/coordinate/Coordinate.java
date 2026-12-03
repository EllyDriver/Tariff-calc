package ru.fastdelivery.domain.common.coordinate;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * Общий класс координаты
 *
 * @param latitude широта
 * @param longitude долгота
 */
public record Coordinate(
        @NotNull BigDecimal latitude,
        @NotNull BigDecimal longitude) {
}
