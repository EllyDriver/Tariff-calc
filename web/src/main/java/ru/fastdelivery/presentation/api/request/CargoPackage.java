package ru.fastdelivery.presentation.api.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.math.BigInteger;

public record CargoPackage(
        @Schema(description = "Вес упаковки, граммы", example = "4056")
        @NotNull(message = "Weight of package cannot be null!")
        BigInteger weight,
        @Schema(description = "Длина упаковки, миллиметры", example = "1120")
        @NotNull(message = "Length of package cannot be null!")
        BigInteger length,
        @Schema(description = "Ширина упаковки, миллиметры", example = "560")
        @NotNull(message = "Width of package cannot be null!")
        BigInteger width,
        @Schema(description = "Высота упаковки, миллиметры", example = "730")
        @NotNull(message = "Height of package cannot be null!")
        BigInteger height
) {
}
