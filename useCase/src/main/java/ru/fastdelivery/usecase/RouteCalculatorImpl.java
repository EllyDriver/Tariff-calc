package ru.fastdelivery.usecase;

import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.distance.DistanceUtils;
import org.locationtech.spatial4j.shape.Point;
import ru.fastdelivery.domain.common.coordinate.Coordinate;
import ru.fastdelivery.usecase.config.CoordsPropsUseCase;

import java.math.BigDecimal;

public class RouteCalculatorImpl implements RouteCalculator {

    private final CoordsPropsUseCase coordinationProperties;

    public RouteCalculatorImpl(CoordsPropsUseCase coordinationProperties) {
        this.coordinationProperties = coordinationProperties;
    }

    @Override
    public BigDecimal calculate(Coordinate origin, Coordinate destination) {
        if (!isWithinBounds(origin) || !isWithinBounds(destination)) {
            throw new IllegalArgumentException("Origin or destination coordinate is out of bounds");
        }
        SpatialContext ctx = SpatialContext.GEO;
        Point p1 = ctx.getShapeFactory().pointXY(origin.longitude().doubleValue(),
                origin.latitude().doubleValue());
        Point p2 = ctx.getShapeFactory().pointXY(destination.longitude().doubleValue(),
                destination.latitude().doubleValue());

        double distDeg = ctx.getDistCalc().distance(p1, p2);
        double distKm = DistanceUtils.degrees2Dist(distDeg, DistanceUtils.EARTH_MEAN_RADIUS_KM);
        return BigDecimal.valueOf(distKm);
    }

    private boolean isWithinBounds(Coordinate coordinate) {
        BigDecimal lat = coordinate.latitude();
        BigDecimal lon = coordinate.longitude();
        if (lat.compareTo(coordinationProperties.latitudeMin()) < 0) {
            return false;
        } else if (lat.compareTo(coordinationProperties.latitudeMax()) > 0) {
            return false;
        }
        if (lon.compareTo(coordinationProperties.longitudeMin()) < 0) {
            return false;
        } else if (lon.compareTo(coordinationProperties.longitudeMax()) > 0) {
            return false;
        }
        return true;
    }
}
