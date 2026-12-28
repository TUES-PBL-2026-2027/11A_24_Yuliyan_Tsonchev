package bg.tues.goldenspot.domain.equipment.state;

import bg.tues.goldenspot.domain.equipment.EquipmentStatus;

public interface EquipmentState {

    EquipmentStatus status();

    default EquipmentState pack() {
        throw new IllegalStatusChangeException(status(), "pack");
    }

    default EquipmentState unpack() {
        throw new IllegalStatusChangeException(status(), "unpack");
    }

    default EquipmentState rentOut() {
        throw new IllegalStatusChangeException(status(), "rent out");
    }

    default EquipmentState returnFromRent() {
        throw new IllegalStatusChangeException(status(), "return from rent");
    }

    default EquipmentState sendToService() {
        throw new IllegalStatusChangeException(status(), "send to service");
    }

    default EquipmentState finishService() {
        throw new IllegalStatusChangeException(status(), "finish service for");
    }

    default EquipmentState returnToOwner() {
        throw new IllegalStatusChangeException(status(), "return to owner");
    }
}