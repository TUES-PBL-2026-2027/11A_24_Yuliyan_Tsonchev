package bg.tues.goldenspot.infrastructure.equipment;

import bg.tues.goldenspot.domain.equipment.Equipment;
import bg.tues.goldenspot.domain.equipment.EquipmentRepository;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class PostgresEquipmentRepository implements EquipmentRepository {

    private final EquipmentJpaRepository jpaRepository;

    public PostgresEquipmentRepository(EquipmentJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Equipment> findById(Long id) {
        return jpaRepository.findById(id).map(entity -> entity.toDomain());
    }

    @Override
    public Equipment save(Equipment equipment) {
        EquipmentEntity saved = jpaRepository.save(EquipmentEntity.fromDomain(equipment));
        return saved.toDomain();
    }
}
