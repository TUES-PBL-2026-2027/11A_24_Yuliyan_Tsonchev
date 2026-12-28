package bg.tues.goldenspot.infrastructure.session;

import static org.assertj.core.api.Assertions.assertThat;

import bg.tues.goldenspot.application.ShootSessionService;
import bg.tues.goldenspot.domain.equipment.Equipment;
import bg.tues.goldenspot.domain.equipment.EquipmentRepository;
import bg.tues.goldenspot.domain.equipment.EquipmentStatus;
import bg.tues.goldenspot.domain.equipment.Ownership;
import bg.tues.goldenspot.domain.location.Location;
import bg.tues.goldenspot.domain.location.LocationRepository;
import bg.tues.goldenspot.domain.session.ShootSession;
import bg.tues.goldenspot.domain.session.ShootSessionRepository;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

// Uses the real database from docker compose. Every test is rolled back at the end.
@SpringBootTest
@Transactional
class ShootSessionDatabaseTest {

    private static final LocalDate DATE = LocalDate.of(2027, 6, 15);

    @Autowired
    private ShootSessionService service;

    @Autowired
    private ShootSessionRepository sessionRepository;

    @Autowired
    private LocationRepository locationRepository;

    @Autowired
    private EquipmentRepository equipmentRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void packAndUnpack_areSavedInDatabase() {
        Location place = locationRepository.save(new Location(null, "Test place", 42.0, 25.0,
                Set.of(), Set.of(), Set.of()));
        Equipment lens = equipmentRepository.save(new Equipment("Sony 85mm", Ownership.OWNED));
        ShootSession session = service.plan(place.getId(), DATE);

        service.packEquipment(session.getId(), lens.getId());
        writeToDatabase();

        ShootSession packed = sessionRepository.findById(session.getId()).orElseThrow();
        assertThat(packed.getDate()).isEqualTo(DATE);
        assertThat(packed.getEquipmentIds()).containsExactly(lens.getId());
        assertThat(equipmentRepository.findById(lens.getId()).orElseThrow().getStatus())
                .isEqualTo(EquipmentStatus.PACKED_FOR_SHOOT);

        service.unpackEquipment(session.getId(), lens.getId());
        writeToDatabase();

        assertThat(sessionRepository.findById(session.getId()).orElseThrow().getEquipmentIds()).isEmpty();
        assertThat(equipmentRepository.findById(lens.getId()).orElseThrow().getStatus())
                .isEqualTo(EquipmentStatus.AVAILABLE);
    }

    private void writeToDatabase() {
        entityManager.flush();
        entityManager.clear();
    }
}
