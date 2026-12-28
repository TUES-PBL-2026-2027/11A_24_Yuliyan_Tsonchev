package bg.tues.goldenspot.domain.equipment.state;

import bg.tues.goldenspot.domain.equipment.EquipmentStatus;

public class ReturnedToOwnerState implements EquipmentState {

    @Override
    public EquipmentStatus status() {
        return EquipmentStatus.RETURNED_TO_OWNER;
    }
}