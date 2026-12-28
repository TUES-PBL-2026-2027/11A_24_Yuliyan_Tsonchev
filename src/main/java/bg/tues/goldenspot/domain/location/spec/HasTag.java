package bg.tues.goldenspot.domain.location.spec;

import bg.tues.goldenspot.domain.location.Location;

public record HasTag(String tag) implements LocationSpecification {

    @Override
    public boolean isSatisfiedBy(Location location) {
        return location.hasTag(tag);
    }
}