package bg.tues.goldenspot.domain.session;

import java.util.Optional;

public interface ShootSessionRepository {

    Optional<ShootSession> findById(Long id);

    ShootSession save(ShootSession session);
}
