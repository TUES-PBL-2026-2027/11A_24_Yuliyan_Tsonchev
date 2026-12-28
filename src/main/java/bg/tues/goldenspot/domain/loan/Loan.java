package bg.tues.goldenspot.domain.loan;

import java.time.LocalDate;

public class Loan {

    private final Long id;
    private final Long equipmentId;
    private final String borrower;
    private final LocalDate lentAt;
    private final LocalDate dueDate;
    private LocalDate returnedAt;

    public Loan(Long equipmentId, String borrower, LocalDate lentAt, LocalDate dueDate) {
        this(null, equipmentId, borrower, lentAt, dueDate, null);
    }

    public Loan(Long id, Long equipmentId, String borrower,
                LocalDate lentAt, LocalDate dueDate, LocalDate returnedAt) {
        if (borrower == null || borrower.isBlank()) {
            throw new IllegalArgumentException("Borrower is required");
        }
        if (dueDate.isBefore(lentAt)) {
            throw new IllegalArgumentException("Due date cannot be before the lending date");
        }
        this.id = id;
        this.equipmentId = equipmentId;
        this.borrower = borrower;
        this.lentAt = lentAt;
        this.dueDate = dueDate;
        this.returnedAt = returnedAt;
    }

    public boolean isOpen() {
        return returnedAt == null;
    }

    public boolean isOverdue(LocalDate today) {
        return isOpen() && today.isAfter(dueDate);
    }

    public void markReturned(LocalDate date) {
        if (!isOpen()) {
            throw new LoanAlreadyReturnedException();
        }
        returnedAt = date;
    }

    public Long getId() {
        return id;
    }

    public Long getEquipmentId() {
        return equipmentId;
    }

    public String getBorrower() {
        return borrower;
    }

    public LocalDate getLentAt() {
        return lentAt;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnedAt() {
        return returnedAt;
    }
}
