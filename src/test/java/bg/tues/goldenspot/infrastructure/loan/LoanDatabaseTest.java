package bg.tues.goldenspot.infrastructure.loan;

import static org.assertj.core.api.Assertions.assertThat;

import bg.tues.goldenspot.application.LoanService;
import bg.tues.goldenspot.domain.equipment.Equipment;
import bg.tues.goldenspot.domain.equipment.EquipmentRepository;
import bg.tues.goldenspot.domain.equipment.EquipmentStatus;
import bg.tues.goldenspot.domain.equipment.Ownership;
import bg.tues.goldenspot.domain.loan.Loan;
import bg.tues.goldenspot.domain.loan.LoanRepository;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

// Uses the real database from docker compose. Every test is rolled back at the end.
@SpringBootTest
@Transactional
class LoanDatabaseTest {

    private static final LocalDate TODAY = LocalDate.of(2026, 12, 28);
    private static final LocalDate DUE = LocalDate.of(2027, 1, 10);

    @Autowired
    private LoanService service;

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private EquipmentRepository equipmentRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void lendAndReturn_areSavedInDatabase() {
        Equipment lens = equipmentRepository.save(new Equipment("Sony 85mm", Ownership.OWNED));

        Loan loan = service.lend(lens.getId(), "Ivan", TODAY, DUE);
        writeToDatabase();

        assertThat(loanRepository.findById(loan.getId()).orElseThrow().isOpen()).isTrue();
        assertThat(equipmentRepository.findById(lens.getId()).orElseThrow().getStatus())
                .isEqualTo(EquipmentStatus.RENTED_OUT);

        service.returnLoan(loan.getId(), DUE);
        writeToDatabase();

        assertThat(loanRepository.findById(loan.getId()).orElseThrow().getReturnedAt()).isEqualTo(DUE);
        assertThat(equipmentRepository.findById(lens.getId()).orElseThrow().getStatus())
                .isEqualTo(EquipmentStatus.AVAILABLE);
    }

    private void writeToDatabase() {
        entityManager.flush();
        entityManager.clear();
    }
}
