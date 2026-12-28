package bg.tues.goldenspot.domain.equipment;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import bg.tues.goldenspot.domain.equipment.state.IllegalStatusChangeException;
import org.junit.jupiter.api.Test;

class EquipmentTest {

    @Test
    void pack_whenAvailable_becomesPacked() {
        Equipment lens = new Equipment("Sony 85mm", Ownership.OWNED);

        lens.pack();

        assertThat(lens.getStatus()).isEqualTo(EquipmentStatus.PACKED_FOR_SHOOT);
    }

    @Test
    void pack_whenInService_throwsException() {
        Equipment lens = new Equipment("Sony 85mm", Ownership.OWNED);
        lens.sendToService();

        assertThatThrownBy(() -> lens.pack())
                .isInstanceOf(IllegalStatusChangeException.class);
        assertThat(lens.getStatus()).isEqualTo(EquipmentStatus.IN_SERVICE);
    }

    @Test
    void returnFromRent_whenRentedOut_becomesAvailable() {
        Equipment lens = new Equipment("Sony 85mm", Ownership.OWNED);
        lens.rentOut();

        lens.returnFromRent();

        assertThat(lens.getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
    }

    @Test
    void rentOut_whenBorrowed_throwsException() {
        Equipment tripod = new Equipment("Tripod", Ownership.BORROWED);

        assertThatThrownBy(() -> tripod.rentOut())
                .isInstanceOf(OwnershipException.class);
    }
}