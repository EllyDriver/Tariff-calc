package ru.fastdelivery.usecase;

import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.distance.DistanceUtils;
import org.locationtech.spatial4j.shape.Point;
import ru.fastdelivery.domain.common.coordinate.Coordinate;
import ru.fastdelivery.usecase.config.CoordsPropsUseCase;

import java.math.BigDecimal;

public class RouteCalculatorImpl implements RouteCalculator {

    private final CoordsPropsUseCase coordinateProperties;

    public RouteCalculatorImpl(CoordsPropsUseCase coordinateProperties) {
        this.coordinateProperties = coordinateProperties;
    }

    @Override
    public BigDecimal calculate(Coordinate departure, Coordinate destination) {
        if (!isWithinBounds(departure) || !isWithinBounds(destination)) {
            throw new IllegalArgumentException("Departure or destination coordinate is out of bounds");
        }
        SpatialContext ctx = SpatialContext.GEO;
        Point p1 = ctx.getShapeFactory().pointXY(departure.longitude().doubleValue(),
                departure.latitude().doubleValue());
        Point p2 = ctx.getShapeFactory().pointXY(destination.longitude().doubleValue(),
                destination.latitude().doubleValue());

        double distDeg = ctx.getDistCalc().distance(p1, p2);
        double distKm = DistanceUtils.degrees2Dist(distDeg, DistanceUtils.EARTH_MEAN_RADIUS_KM);
        return BigDecimal.valueOf(distKm);
    }

    private boolean isWithinBounds(Coordinate coordinate) {
        BigDecimal lat = coordinate.latitude();
        BigDecimal lon = coordinate.longitude();
        if (lat.compareTo(coordinateProperties.latitudeMin()) < 0) {
            return false;
        } else if (lat.compareTo(coordinateProperties.latitudeMax()) > 0) {
            return false;
        }
        if (lon.compareTo(coordinateProperties.longitudeMin()) < 0) {
            return false;
        } else return lon.compareTo(coordinateProperties.longitudeMax()) <= 0;
    }
}
