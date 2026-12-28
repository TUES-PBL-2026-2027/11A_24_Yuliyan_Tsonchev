package bg.tues.goldenspot.domain.location.spec;

import bg.tues.goldenspot.domain.location.Location;

public interface LocationSpecification {

    boolean isSatisfiedBy(Location location);

    default LocationSpecification and(LocationSpecification other) {
        return location -> this.isSatisfiedBy(location) && other.isSatisfiedBy(location);
    }

    default LocationSpecification or(LocationSpecification other) {
        return location -> this.isSatisfiedBy(location) || other.isSatisfiedBy(location);
    }

    default LocationSpecification not() {
        return location -> !this.isSatisfiedBy(location);
    }
}