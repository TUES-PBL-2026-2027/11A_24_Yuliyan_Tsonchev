package bg.tues.goldenspot.domain.equipment.state;

import bg.tues.goldenspot.domain.equipment.EquipmentStatus;

public interface EquipmentState {

    EquipmentStatus status();

    static EquipmentState from(EquipmentStatus status) {
        return switch (status) {
            case AVAILABLE -> new AvailableState();
            case PACKED_FOR_SHOOT -> new PackedState();
            case RENTED_OUT -> new RentedOutState();
            case IN_SERVICE -> new InServiceState();
            case RETURNED_TO_OWNER -> new ReturnedToOwnerState();
        };
    }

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