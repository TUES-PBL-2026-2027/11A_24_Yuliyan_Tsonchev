package bg.tues.goldenspot.infrastructure.session;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ShootSessionJpaRepository extends JpaRepository<ShootSessionEntity, Long> {
}
