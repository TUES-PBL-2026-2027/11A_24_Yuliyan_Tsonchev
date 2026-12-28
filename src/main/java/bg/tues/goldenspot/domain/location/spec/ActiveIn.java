package bg.tues.goldenspot.domain.location.spec;

import bg.tues.goldenspot.domain.location.Location;
import java.time.Month;

public record ActiveIn(Month month) implements LocationSpecification {

    @Override
    public boolean isSatisfiedBy(Location location) {
        return location.isActiveIn(month);
    }
}