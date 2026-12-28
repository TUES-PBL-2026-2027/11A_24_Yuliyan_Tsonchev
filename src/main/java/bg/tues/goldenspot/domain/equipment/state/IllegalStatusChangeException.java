package bg.tues.goldenspot.domain.equipment.state;

import bg.tues.goldenspot.domain.equipment.EquipmentStatus;

public class IllegalStatusChangeException extends RuntimeException {

    public IllegalStatusChangeException(EquipmentStatus current, String action) {
        super("Cannot " + action + " equipment with status " + current);
    }
}