package ru.fastdelivery.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.fastdelivery.domain.common.currency.CurrencyFactory;
import ru.fastdelivery.domain.common.currency.CurrencyPropertiesProvider;
import ru.fastdelivery.properties.provider.CoordinateProperties;
import ru.fastdelivery.usecase.*;
import ru.fastdelivery.usecase.config.CoordsPropsUseCase;

/**
 * Определение реализаций бинов для всех модулей приложения
 */
@Configuration
public class Beans {

    @Bean
    public CurrencyFactory currencyFactory(CurrencyPropertiesProvider currencyProperties) {
        return new CurrencyFactory(currencyProperties);
    }

    @Bean
    public TariffCalculateUseCase tariffCalculateUseCase(WeightPriceProvider weightPriceProvider,
                                                         VolumePriceProvider volumePriceProvider,
                                                         RouteCalculator routeCalculator) {
        return new TariffCalculateUseCase(weightPriceProvider, volumePriceProvider,
                routeCalculator);
    }

    @Bean
    public RouteCalculator routeCalculator(CoordinateProperties properties) {
        CoordsPropsUseCase properiesUseCase = new CoordsPropsUseCase(
                properties.latitudeMin(),
                properties.latitudeMax(),
                properties.longitudeMin(),
                properties.longitudeMax()
        );
        return new RouteCalculatorImpl(properiesUseCase);
    }
}
