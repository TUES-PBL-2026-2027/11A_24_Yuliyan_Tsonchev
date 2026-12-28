package bg.tues.goldenspot.domain.equipment.state;

import bg.tues.goldenspot.domain.equipment.EquipmentStatus;

public class PackedState implements EquipmentState {

    @Override
    public EquipmentStatus status() {
        return EquipmentStatus.PACKED_FOR_SHOOT;
    }

    @Override
    public EquipmentState unpack() {
        return new AvailableState();
    }
}