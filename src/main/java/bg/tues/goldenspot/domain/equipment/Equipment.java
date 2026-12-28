package bg.tues.goldenspot.domain.equipment;

import bg.tues.goldenspot.domain.equipment.state.AvailableState;
import bg.tues.goldenspot.domain.equipment.state.EquipmentState;

public class Equipment {

    private final Long id;
    private final String name;
    private final Ownership ownership;
    private EquipmentState state;

    public Equipment(String name, Ownership ownership) {
        this(null, name, ownership, new AvailableState());
    }

    public Equipment(Long id, String name, Ownership ownership, EquipmentState state) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Equipment name is required");
        }
        this.id = id;
        this.name = name;
        this.ownership = ownership;
        this.state = state;
    }

    public void pack() {
        state = state.pack();
    }

    public void unpack() {
        state = state.unpack();
    }

    public void rentOut() {
        if (ownership != Ownership.OWNED) {
            throw new OwnershipException("Cannot rent out borrowed equipment");
        }
        state = state.rentOut();
    }

    public void returnFromRent() {
        state = state.returnFromRent();
    }

    public void sendToService() {
        state = state.sendToService();
    }

    public void finishService() {
        state = state.finishService();
    }

    public void returnToOwner() {
        if (ownership != Ownership.BORROWED) {
            throw new OwnershipException("Cannot return your own equipment to an owner");
        }
        state = state.returnToOwner();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Ownership getOwnership() {
        return ownership;
    }

    public EquipmentStatus getStatus() {
        return state.status();
    }
}