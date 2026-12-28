package bg.tues.goldenspot.infrastructure.session;

import bg.tues.goldenspot.domain.session.ShootSession;
import bg.tues.goldenspot.domain.session.ShootSessionRepository;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class PostgresShootSessionRepository implements ShootSessionRepository {

    private final ShootSessionJpaRepository jpaRepository;

    public PostgresShootSessionRepository(ShootSessionJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<ShootSession> findById(Long id) {
        return jpaRepository.findById(id).map(entity -> entity.toDomain());
    }

    @Override
    public ShootSession save(ShootSession session) {
        ShootSessionEntity saved = jpaRepository.save(ShootSessionEntity.fromDomain(session));
        return saved.toDomain();
    }
}
