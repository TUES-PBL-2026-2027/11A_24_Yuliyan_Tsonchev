package bg.tues.goldenspot.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import bg.tues.goldenspot.domain.NotFoundException;
import bg.tues.goldenspot.domain.equipment.Equipment;
import bg.tues.goldenspot.domain.equipment.EquipmentStatus;
import bg.tues.goldenspot.domain.equipment.Ownership;
import bg.tues.goldenspot.domain.equipment.state.AvailableState;
import bg.tues.goldenspot.domain.equipment.state.IllegalStatusChangeException;
import bg.tues.goldenspot.domain.location.Location;
import bg.tues.goldenspot.domain.session.ShootSession;
import java.time.LocalDate;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ShootSessionServiceTest {

    private static final LocalDate DATE = LocalDate.of(2027, 6, 15);

    private final InMemoryEquipmentRepository equipmentRepository = new InMemoryEquipmentRepository();
    private final InMemoryLocationRepository locationRepository = new InMemoryLocationRepository();
    private final InMemoryShootSessionRepository sessionRepository = new InMemoryShootSessionRepository();
    private final ShootSessionService service =
            new ShootSessionService(sessionRepository, locationRepository, equipmentRepository);

    private Equipment lens;

    @BeforeEach
    void setUp() {
        lens = new Equipment(1L, "Sony 85mm", Ownership.OWNED, new AvailableState());
        equipmentRepository.save(lens);
        locationRepository.save(new Location(1L, "Vitosha", 42.56, 23.28,
                Set.of(), Set.of(), Set.of()));
    }

    @Test
    void plan_whenLocationDoesNotExist_throwsException() {
        assertThatThrownBy(() -> service.plan(99L, DATE))
                .isInstanceOf(NotFoundException.class);
    }

    @Test
    void packEquipment_addsItToSessionAndChangesStatus() {
        ShootSession session = service.plan(1L, DATE);

        ShootSession updated = service.packEquipment(session.getId(), 1L);

        assertThat(updated.getEquipmentIds().contains(1L)).isTrue();
        assertThat(lens.getStatus()).isEqualTo(EquipmentStatus.PACKED_FOR_SHOOT);
    }

    @Test
    void packEquipment_whenRentedOut_throwsExceptionAndSessionStaysEmpty() {
        ShootSession session = service.plan(1L, DATE);
        lens.rentOut();

        assertThatThrownBy(() -> service.packEquipment(session.getId(), 1L))
                .isInstanceOf(IllegalStatusChangeException.class);
        assertThat(session.getEquipmentIds()).isEmpty();
    }

    @Test
    void unpackEquipment_makesItAvailableAgain() {
        ShootSession session = service.plan(1L, DATE);
        service.packEquipment(session.getId(), 1L);

        ShootSession updated = service.unpackEquipment(session.getId(), 1L);

        assertThat(updated.getEquipmentIds()).isEmpty();
        assertThat(lens.getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
    }

    @Test
    void unpackEquipment_whenPackedForAnotherSession_throwsException() {
        ShootSession first = service.plan(1L, DATE);
        ShootSession second = service.plan(1L, DATE.plusDays(1));
        service.packEquipment(first.getId(), 1L);

        assertThatThrownBy(() -> service.unpackEquipment(second.getId(), 1L))
                .isInstanceOf(NotFoundException.class);
        assertThat(lens.getStatus()).isEqualTo(EquipmentStatus.PACKED_FOR_SHOOT);
    }
}
