package ru.fastdelivery.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ru.fastdelivery.domain.common.coordinate.Coordinate;
import ru.fastdelivery.domain.common.price.Price;
import ru.fastdelivery.domain.delivery.shipment.Shipment;

import javax.inject.Named;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Slf4j
@Named
@RequiredArgsConstructor
public class TariffCalculateUseCase {
    private final WeightPriceProvider weightPriceProvider;
    private final VolumePriceProvider volumePriceProvider;
    private final RouteCalculator routeCalculator;

    private static final BigDecimal MIN_ROUTE = BigDecimal.valueOf(450);

    /**
     * Расчет окончательной стоимости на основе базовой стоимости
     *
     * @param shipment посылка для расчета базовой стоимости на основе веса и объема
     * @param departure координата пункта отправления
     * @param destination координата пункта назначения
     * @return Price итоговая цена
     */
    public Price totalCalculate(Shipment shipment, Coordinate departure, Coordinate destination) {
        Price basicPrice = calculate(shipment);
        BigDecimal routeLength = routeCalculator.calculate(departure, destination);
        if (routeLength.compareTo(MIN_ROUTE) <= 0) {
            return basicPrice;
        }
        return basicPrice.multiply(routeLength.divide(MIN_ROUTE, 10, RoundingMode.CEILING));
    }

    public Price calculate(Shipment shipment) {
        BigDecimal weightAllPackagesKg = shipment.weightAllPackages().kilograms();
        log.info("weightAllPackagesKg = {}", weightAllPackagesKg);
        BigDecimal measureAllPackagesCubicMeters = shipment.measureAllPackages().volumeCubicMeters();
        log.info("measureAllPackagesCubicMeters = {}", measureAllPackagesCubicMeters);

        Price minimalPrice = weightPriceProvider.minimalPrice();
        Price pricePerKg = weightPriceProvider
                .costPerKg()
                .multiply(weightAllPackagesKg)
                .max(minimalPrice);
        log.info("pricePerKg.max(minimalPrice) = {}",
                pricePerKg.amount().setScale(2, RoundingMode.HALF_UP));

        Price pricePerCubicMeter = volumePriceProvider
                .costPerCubicMeter()
                .multiply(measureAllPackagesCubicMeters);
        log.info("pricePerCubicMeter = {}",
                pricePerCubicMeter.amount().setScale(2, RoundingMode.HALF_UP));

        return pricePerCubicMeter.max(pricePerKg);
    }

    public Price minimalPrice() {
        return weightPriceProvider.minimalPrice();
    }
}
