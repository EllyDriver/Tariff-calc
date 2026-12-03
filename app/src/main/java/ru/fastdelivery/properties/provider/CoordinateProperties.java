package ru.fastdelivery.properties.provider;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.math.BigDecimal;

@ConfigurationProperties("coordinates")
public record CoordinateProperties(
        BigDecimal latitudeMin,
        BigDecimal latitudeMax,
        BigDecimal longitudeMin,
        BigDecimal longitudeMax
) {
}
