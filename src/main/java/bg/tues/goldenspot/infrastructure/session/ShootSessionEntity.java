package bg.tues.goldenspot.infrastructure.session;

import bg.tues.goldenspot.domain.session.ShootSession;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "shoot_session")
public class ShootSessionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long locationId;
    private LocalDate shootDate;

    @ElementCollection
    @CollectionTable(name = "session_equipment", joinColumns = @JoinColumn(name = "session_id"))
    @Column(name = "equipment_id")
    private Set<Long> equipmentIds = new HashSet<>();

    protected ShootSessionEntity() {
        // JPA needs an empty constructor
    }

    public static ShootSessionEntity fromDomain(ShootSession session) {
        ShootSessionEntity entity = new ShootSessionEntity();
        entity.id = session.getId();
        entity.locationId = session.getLocationId();
        entity.shootDate = session.getDate();
        entity.equipmentIds = new HashSet<>(session.getEquipmentIds());
        return entity;
    }

    public ShootSession toDomain() {
        return new ShootSession(id, locationId, shootDate, equipmentIds);
    }
}
