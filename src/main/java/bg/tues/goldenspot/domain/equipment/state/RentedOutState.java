package bg.tues.goldenspot.domain.equipment.state;

import bg.tues.goldenspot.domain.equipment.EquipmentStatus;

public class RentedOutState implements EquipmentState {

    @Override
    public EquipmentStatus status() {
        return EquipmentStatus.RENTED_OUT;
    }

    @Override
    public EquipmentState returnFromRent() {
        return new AvailableState();
    }
}