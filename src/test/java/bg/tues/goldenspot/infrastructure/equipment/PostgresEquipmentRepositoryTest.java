package bg.tues.goldenspot.infrastructure.equipment;

import static org.assertj.core.api.Assertions.assertThat;

import bg.tues.goldenspot.domain.equipment.Equipment;
import bg.tues.goldenspot.domain.equipment.EquipmentRepository;
import bg.tues.goldenspot.domain.equipment.EquipmentStatus;
import bg.tues.goldenspot.domain.equipment.Ownership;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

// Uses the real database from docker compose. Every test is rolled back at the end.
@SpringBootTest
@Transactional
class PostgresEquipmentRepositoryTest {

    @Autowired
    private EquipmentRepository repository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void save_thenFind_returnsSameEquipment() {
        Equipment saved = repository.save(new Equipment("Sony 85mm", Ownership.OWNED));
        writeToDatabase();

        Equipment found = repository.findById(saved.getId()).orElseThrow();

        assertThat(found.getName()).isEqualTo("Sony 85mm");
        assertThat(found.getOwnership()).isEqualTo(Ownership.OWNED);
        assertThat(found.getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
    }

    @Test
    void save_afterStatusChange_updatesStatus() {
        Equipment lens = repository.save(new Equipment("Sony 85mm", Ownership.OWNED));
        lens.rentOut();
        repository.save(lens);
        writeToDatabase();

        Equipment found = repository.findById(lens.getId()).orElseThrow();

        assertThat(found.getStatus()).isEqualTo(EquipmentStatus.RENTED_OUT);
    }

    // Sends the changes to PostgreSQL and forgets them, so the next find really reads from the database
    private void writeToDatabase() {
        entityManager.flush();
        entityManager.clear();
    }
}
