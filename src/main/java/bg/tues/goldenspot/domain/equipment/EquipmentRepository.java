package bg.tues.goldenspot.domain.equipment;

import java.util.Optional;

public interface EquipmentRepository {

    Optional<Equipment> findById(Long id);

    Equipment save(Equipment equipment);
}
