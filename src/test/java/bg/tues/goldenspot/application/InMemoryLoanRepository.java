package bg.tues.goldenspot.application;

import bg.tues.goldenspot.domain.loan.Loan;
import bg.tues.goldenspot.domain.loan.LoanRepository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

class InMemoryLoanRepository implements LoanRepository {

    private final Map<Long, Loan> loans = new HashMap<>();
    private long nextId = 1;

    @Override
    public Optional<Loan> findById(Long id) {
        return Optional.ofNullable(loans.get(id));
    }

    @Override
    public List<Loan> findOpen() {
        return loans.values().stream().filter(Loan::isOpen).toList();
    }

    @Override
    public Loan save(Loan loan) {
        Loan saved = loan;
        if (loan.getId() == null) {
            // the real database will generate the id, here we do it ourselves
            saved = new Loan(nextId++, loan.getEquipmentId(), loan.getBorrower(),
                    loan.getLentAt(), loan.getDueDate(), loan.getReturnedAt());
        }
        loans.put(saved.getId(), saved);
        return saved;
    }
}
