package bg.tues.goldenspot.domain.equipment.state;

import bg.tues.goldenspot.domain.equipment.EquipmentStatus;

public class InServiceState implements EquipmentState {

    @Override
    public EquipmentStatus status() {
        return EquipmentStatus.IN_SERVICE;
    }

    @Override
    public EquipmentState finishService() {
        return new AvailableState();
    }
}