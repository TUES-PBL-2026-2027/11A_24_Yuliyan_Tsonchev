package bg.tues.goldenspot.infrastructure.loan;

import bg.tues.goldenspot.domain.loan.Loan;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "loan")
public class LoanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long equipmentId;
    private String borrower;
    private LocalDate lentAt;
    private LocalDate dueDate;
    private LocalDate returnedAt;

    protected LoanEntity() {
        // JPA needs an empty constructor
    }

    public static LoanEntity fromDomain(Loan loan) {
        LoanEntity entity = new LoanEntity();
        entity.id = loan.getId();
        entity.equipmentId = loan.getEquipmentId();
        entity.borrower = loan.getBorrower();
        entity.lentAt = loan.getLentAt();
        entity.dueDate = loan.getDueDate();
        entity.returnedAt = loan.getReturnedAt();
        return entity;
    }

    public Loan toDomain() {
        return new Loan(id, equipmentId, borrower, lentAt, dueDate, returnedAt);
    }
}
