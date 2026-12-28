package bg.tues.goldenspot.infrastructure.location;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LocationJpaRepository extends JpaRepository<LocationEntity, Long> {
}
