package bg.tues.goldenspot.application;

import bg.tues.goldenspot.domain.equipment.Equipment;
import bg.tues.goldenspot.domain.equipment.EquipmentRepository;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

class InMemoryEquipmentRepository implements EquipmentRepository {

    private final Map<Long, Equipment> items = new HashMap<>();

    @Override
    public Optional<Equipment> findById(Long id) {
        return Optional.ofNullable(items.get(id));
    }

    @Override
    public Equipment save(Equipment equipment) {
        items.put(equipment.getId(), equipment);
        return equipment;
    }
}
