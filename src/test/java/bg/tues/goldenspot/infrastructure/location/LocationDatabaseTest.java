package bg.tues.goldenspot.infrastructure.location;

import static org.assertj.core.api.Assertions.assertThat;

import bg.tues.goldenspot.application.LocationSearchService;
import bg.tues.goldenspot.domain.location.City;
import bg.tues.goldenspot.domain.location.LightCondition;
import bg.tues.goldenspot.domain.location.Location;
import bg.tues.goldenspot.domain.location.LocationRepository;
import bg.tues.goldenspot.domain.location.spec.ActiveIn;
import bg.tues.goldenspot.domain.location.spec.HasTag;
import bg.tues.goldenspot.domain.location.spec.LocationSpecification;
import bg.tues.goldenspot.domain.location.spec.WithinRadius;
import jakarta.persistence.EntityManager;
import java.time.Month;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

// Uses the real database from docker compose. Every test is rolled back at the end.
@SpringBootTest
@Transactional
class LocationDatabaseTest {

    @Autowired
    private LocationSearchService searchService;

    @Autowired
    private LocationRepository repository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void search_lavenderInJuneNearStaraZagora_findsStartingLocations() {
        City city = City.STARA_ZAGORA;
        LocationSpecification filter = new HasTag("lavender")
                .and(new ActiveIn(Month.JUNE))
                .and(new WithinRadius(city.getLatitude(), city.getLongitude(), 50));

        List<String> names = searchService.search(filter).stream()
                .map(location -> location.getName())
                .toList();

        assertThat(names).contains("Лавандулови полета край Чирпан", "Лавандулови полета край Казанлък");
        assertThat(names).doesNotContain("Лавандулови полета край Ген. Тошево", "Ковачевица");
    }

    @Test
    void save_thenFind_returnsSameLocation() {
        Location saved = repository.save(new Location(null, "Test place", 42.0, 25.0,
                Set.of("lake", "brand-new-tag"), Set.of(Month.MAY), Set.of(LightCondition.NIGHT)));
        entityManager.flush();
        entityManager.clear();

        Location found = repository.findById(saved.getId()).orElseThrow();

        assertThat(found.getName()).isEqualTo("Test place");
        assertThat(found.getTags()).containsExactlyInAnyOrder("lake", "brand-new-tag");
        assertThat(found.getActiveMonths()).containsExactly(Month.MAY);
        assertThat(found.getLightConditions()).containsExactly(LightCondition.NIGHT);
    }
}
