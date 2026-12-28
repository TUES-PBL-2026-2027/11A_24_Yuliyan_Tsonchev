package bg.tues.goldenspot.domain.equipment.state;

import bg.tues.goldenspot.domain.equipment.EquipmentStatus;

public class AvailableState implements EquipmentState {

    @Override
    public EquipmentStatus status() {
        return EquipmentStatus.AVAILABLE;
    }

    @Override
    public EquipmentState pack() {
        return new PackedState();
    }

    @Override
    public EquipmentState rentOut() {
        return new RentedOutState();
    }

    @Override
    public EquipmentState sendToService() {
        return new InServiceState();
    }

    @Override
    public EquipmentState returnToOwner() {
        return new ReturnedToOwnerState();
    }
}