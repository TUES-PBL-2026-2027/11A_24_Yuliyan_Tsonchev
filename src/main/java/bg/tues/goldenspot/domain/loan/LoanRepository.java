package bg.tues.goldenspot.domain.loan;

import java.util.List;
import java.util.Optional;

public interface LoanRepository {

    Optional<Loan> findById(Long id);

    List<Loan> findOpen();

    Loan save(Loan loan);
}
