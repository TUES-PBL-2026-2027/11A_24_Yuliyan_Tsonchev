package bg.tues.goldenspot.domain.location.spec;

import bg.tues.goldenspot.domain.location.LightCondition;
import bg.tues.goldenspot.domain.location.Location;

public record HasLight(LightCondition light) implements LocationSpecification {

    @Override
    public boolean isSatisfiedBy(Location location) {
        return location.hasLight(light);
    }
}