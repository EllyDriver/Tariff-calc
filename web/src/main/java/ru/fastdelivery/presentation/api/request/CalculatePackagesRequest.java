package ru.fastdelivery.presentation.api.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Schema(description = "Данные для расчета стоимости доставки")
public record CalculatePackagesRequest(
        @Schema(description = "Список упаковок отправления",
                example = "[{\"weight\": 4056.45, \"length\": 1120, \"width\": 560, \"height\": 730}]")
        @NotNull(message = "Information about packages cannot be null!")
        @NotEmpty
        List<CargoPackage> packages,

        @Schema(description = "Трехбуквенный код валюты", example = "RUB")
        @NotNull(message = "Currency code cannot be null!")
        String currencyCode,

        @Schema(description = "Пункт отправления",
                example = "[{\"latitude\": 55.446008, \"longitude\": 65.339151}]")
        @NotNull(message = "Departure coordinate cannot be null!")
        RouteCoordinate departure,

        @Schema(description = "Пункт прибытия",
                example = "[{\"latitude\": 73.398660, \"longitude\": 55.027532}]")
        @NotNull(message = "Destination coordinate cannot be null!")
        RouteCoordinate destination
) {
}
