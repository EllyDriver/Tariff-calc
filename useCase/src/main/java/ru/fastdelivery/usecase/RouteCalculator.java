package ru.fastdelivery.usecase;

import ru.fastdelivery.domain.common.coordinate.Coordinate;

import java.math.BigDecimal;

public interface RouteCalculator {
    BigDecimal calculate(Coordinate departure, Coordinate destination);
}
