package bg.tues.goldenspot.domain.location.spec;

import static org.assertj.core.api.Assertions.assertThat;

import bg.tues.goldenspot.domain.location.City;
import bg.tues.goldenspot.domain.location.LightCondition;
import bg.tues.goldenspot.domain.location.Location;
import java.time.Month;
import java.util.Set;
import org.junit.jupiter.api.Test;

class LocationSpecificationTest {

    private final Location vitosha = new Location(1L, "Vitosha", 42.56, 23.28,
            Set.of("mountain"), Set.of(Month.JUNE), Set.of(LightCondition.GOLDEN_HOUR));

    @Test
    void and_whenAllMatch_returnsTrue() {
        LocationSpecification filter = new HasTag("mountain")
                .and(new ActiveIn(Month.JUNE))
                .and(new HasLight(LightCondition.GOLDEN_HOUR));

        assertThat(filter.isSatisfiedBy(vitosha)).isTrue();
    }

    @Test
    void and_whenMonthDoesNotMatch_returnsFalse() {
        LocationSpecification filter =
                new HasTag("mountain").and(new ActiveIn(Month.JANUARY));

        assertThat(filter.isSatisfiedBy(vitosha)).isFalse();
    }

    @Test
    void or_whenOneMatches_returnsTrue() {
        LocationSpecification filter = new HasTag("sea").or(new HasTag("mountain"));

        assertThat(filter.isSatisfiedBy(vitosha)).isTrue();
    }

    @Test
    void not_whenTagMatches_returnsFalse() {
        assertThat(new HasTag("mountain").not().isSatisfiedBy(vitosha)).isFalse();
    }

    @Test
    void withinRadius_fromSofia_checksDistance() {
        assertThat(new WithinRadius(42.70, 23.32, 50).isSatisfiedBy(vitosha)).isTrue();
        assertThat(new WithinRadius(42.70, 23.32, 5).isSatisfiedBy(vitosha)).isFalse();
    }
        @Test
    void withinRadius_fromCity_checksDistance() {
        City sofia = City.SOFIA;
        City varna = City.VARNA;

        assertThat(new WithinRadius(sofia.getLatitude(), sofia.getLongitude(), 50)
                .isSatisfiedBy(vitosha)).isTrue();
        assertThat(new WithinRadius(varna.getLatitude(), varna.getLongitude(), 50)
                .isSatisfiedBy(vitosha)).isFalse();
    }
}