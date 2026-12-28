package bg.tues.goldenspot.infrastructure.loan;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanJpaRepository extends JpaRepository<LoanEntity, Long> {

    List<LoanEntity> findByReturnedAtIsNull();
}
