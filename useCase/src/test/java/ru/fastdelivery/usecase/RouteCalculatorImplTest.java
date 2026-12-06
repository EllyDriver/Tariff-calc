package ru.fastdelivery.usecase;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.fastdelivery.domain.common.coordinate.Coordinate;
import ru.fastdelivery.usecase.config.CoordsPropsUseCase;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RouteCalculatorImplTest {

    private final RouteCalculatorImpl routeCalculator = new RouteCalculatorImpl(
            new CoordsPropsUseCase(
                    BigDecimal.valueOf(45),
                    BigDecimal.valueOf(65),
                    BigDecimal.valueOf(30),
                    BigDecimal.valueOf(96)));

    @Test
    @DisplayName("Вычисляет расстояние между корректными координатами")
    void whenCoordinatesAreWithinBounds_thenReturnsDistanceInKilometers() {
        Coordinate departure = new Coordinate(BigDecimal.valueOf(55), BigDecimal.valueOf(37));
        Coordinate destination = new Coordinate(BigDecimal.valueOf(56), BigDecimal.valueOf(38));

        BigDecimal distance = routeCalculator.calculate(departure, destination);

        assertThat(distance.doubleValue()).isBetween(120.0, 140.0);
    }

    @Test
    @DisplayName("Отклоняет координату отправления за пределами допустимой широты")
    void whenOriginLatitudeIsOutOfBounds_thenThrowsException() {
        Coordinate departure = new Coordinate(BigDecimal.valueOf(44), BigDecimal.valueOf(37));
        Coordinate destination = new Coordinate(BigDecimal.valueOf(56), BigDecimal.valueOf(38));

        assertThatThrownBy(() -> routeCalculator.calculate(departure, destination))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Departure or destination coordinate is out of bounds");
    }

    @Test
    @DisplayName("Отклоняет координату назначения за пределами допустимой долготы")
    void whenDestinationLongitudeIsOutOfBounds_thenThrowsException() {
        Coordinate departure = new Coordinate(BigDecimal.valueOf(55), BigDecimal.valueOf(37));
        Coordinate destination = new Coordinate(BigDecimal.valueOf(56), BigDecimal.valueOf(97));

        assertThatThrownBy(() -> routeCalculator.calculate(departure, destination))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Departure or destination coordinate is out of bounds");
    }
}
