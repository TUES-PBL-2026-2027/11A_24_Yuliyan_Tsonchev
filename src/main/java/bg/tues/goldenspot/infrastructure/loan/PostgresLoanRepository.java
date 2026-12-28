package bg.tues.goldenspot.infrastructure.loan;

import bg.tues.goldenspot.domain.loan.Loan;
import bg.tues.goldenspot.domain.loan.LoanRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class PostgresLoanRepository implements LoanRepository {

    private final LoanJpaRepository jpaRepository;

    public PostgresLoanRepository(LoanJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Loan> findById(Long id) {
        return jpaRepository.findById(id).map(entity -> entity.toDomain());
    }

    @Override
    public List<Loan> findOpen() {
        return jpaRepository.findByReturnedAtIsNull().stream()
                .map(entity -> entity.toDomain())
                .toList();
    }

    @Override
    public Loan save(Loan loan) {
        LoanEntity saved = jpaRepository.save(LoanEntity.fromDomain(loan));
        return saved.toDomain();
    }
}
