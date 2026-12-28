package bg.tues.goldenspot.infrastructure.equipment;

import bg.tues.goldenspot.domain.equipment.Equipment;
import bg.tues.goldenspot.domain.equipment.EquipmentStatus;
import bg.tues.goldenspot.domain.equipment.Ownership;
import bg.tues.goldenspot.domain.equipment.state.EquipmentState;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "equipment")
public class EquipmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private Ownership ownership;

    @Enumerated(EnumType.STRING)
    private EquipmentStatus status;

    protected EquipmentEntity() {
        // JPA needs an empty constructor
    }

    public static EquipmentEntity fromDomain(Equipment equipment) {
        EquipmentEntity entity = new EquipmentEntity();
        entity.id = equipment.getId();
        entity.name = equipment.getName();
        entity.ownership = equipment.getOwnership();
        entity.status = equipment.getStatus();
        return entity;
    }

    public Equipment toDomain() {
        return new Equipment(id, name, ownership, EquipmentState.from(status));
    }
}
