package bg.tues.goldenspot.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import bg.tues.goldenspot.domain.NotFoundException;
import bg.tues.goldenspot.domain.equipment.Equipment;
import bg.tues.goldenspot.domain.equipment.EquipmentStatus;
import bg.tues.goldenspot.domain.equipment.Ownership;
import bg.tues.goldenspot.domain.equipment.state.AvailableState;
import bg.tues.goldenspot.domain.equipment.state.IllegalStatusChangeException;
import bg.tues.goldenspot.domain.loan.Loan;
import bg.tues.goldenspot.domain.loan.LoanAlreadyReturnedException;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LoanServiceTest {

    private static final LocalDate TODAY = LocalDate.of(2026, 12, 28);
    private static final LocalDate DUE = LocalDate.of(2027, 1, 10);

    private final InMemoryEquipmentRepository equipmentRepository = new InMemoryEquipmentRepository();
    private final InMemoryLoanRepository loanRepository = new InMemoryLoanRepository();
    private final LoanService service = new LoanService(equipmentRepository, loanRepository);

    private Equipment lens;

    @BeforeEach
    void setUp() {
        lens = new Equipment(1L, "Sony 85mm", Ownership.OWNED, new AvailableState());
        equipmentRepository.save(lens);
    }

    @Test
    void lend_whenAvailable_createsLoanAndChangesStatus() {
        Loan loan = service.lend(1L, "Ivan", TODAY, DUE);

        assertThat(loan.getId()).isNotNull();
        assertThat(loan.isOpen()).isTrue();
        assertThat(lens.getStatus()).isEqualTo(EquipmentStatus.RENTED_OUT);
    }

    @Test
    void lend_whenInService_throwsExceptionAndCreatesNoLoan() {
        lens.sendToService();

        assertThatThrownBy(() -> service.lend(1L, "Ivan", TODAY, DUE))
                .isInstanceOf(IllegalStatusChangeException.class);
        assertThat(loanRepository.findOpen()).isEmpty();
    }

    @Test
    void lend_whenDueDateIsInThePast_keepsEquipmentAvailable() {
        assertThatThrownBy(() -> service.lend(1L, "Ivan", TODAY, TODAY.minusDays(1)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(lens.getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
    }

    @Test
    void lend_whenEquipmentDoesNotExist_throwsException() {
        assertThatThrownBy(() -> service.lend(99L, "Ivan", TODAY, DUE))
                .isInstanceOf(NotFoundException.class);
    }

    @Test
    void returnLoan_makesEquipmentAvailableAgain() {
        Loan loan = service.lend(1L, "Ivan", TODAY, DUE);

        service.returnLoan(loan.getId(), DUE);

        assertThat(lens.getStatus()).isEqualTo(EquipmentStatus.AVAILABLE);
        assertThat(loanRepository.findOpen()).isEmpty();
    }

    @Test
    void returnLoan_whenAlreadyReturned_throwsException() {
        Loan loan = service.lend(1L, "Ivan", TODAY, DUE);
        service.returnLoan(loan.getId(), DUE);

        assertThatThrownBy(() -> service.returnLoan(loan.getId(), DUE))
                .isInstanceOf(LoanAlreadyReturnedException.class);
    }

    @Test
    void findOverdue_returnsOnlyLoansAfterDueDate() {
        service.lend(1L, "Ivan", TODAY, DUE);

        assertThat(service.findOverdue(DUE)).isEmpty();
        assertThat(service.findOverdue(DUE.plusDays(1))).hasSize(1);
    }
}
