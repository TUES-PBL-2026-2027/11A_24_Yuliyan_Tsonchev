package bg.tues.goldenspot.application;

import static org.assertj.core.api.Assertions.assertThat;

import bg.tues.goldenspot.domain.location.Location;
import bg.tues.goldenspot.domain.location.spec.HasTag;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class LocationSearchServiceTest {

    @Test
    void search_returnsOnlyMatchingLocations() {
        InMemoryLocationRepository repository = new InMemoryLocationRepository();
        Location vitosha = new Location(1L, "Vitosha", 42.56, 23.28,
                Set.of("mountain"), Set.of(), Set.of());
        Location varna = new Location(2L, "Varna beach", 43.20, 27.92,
                Set.of("sea"), Set.of(), Set.of());
        repository.save(vitosha);
        repository.save(varna);
        LocationSearchService service = new LocationSearchService(repository);

        assertThat(service.search(new HasTag("sea"))).isEqualTo(List.of(varna));
    }
}
