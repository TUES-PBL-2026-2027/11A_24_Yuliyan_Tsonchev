package bg.tues.goldenspot.application;

import bg.tues.goldenspot.domain.session.ShootSession;
import bg.tues.goldenspot.domain.session.ShootSessionRepository;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

class InMemoryShootSessionRepository implements ShootSessionRepository {

    private final Map<Long, ShootSession> sessions = new HashMap<>();
    private long nextId = 1;

    @Override
    public Optional<ShootSession> findById(Long id) {
        return Optional.ofNullable(sessions.get(id));
    }

    @Override
    public ShootSession save(ShootSession session) {
        ShootSession saved = session;
        if (session.getId() == null) {
            saved = new ShootSession(nextId++, session.getLocationId(),
                    session.getDate(), session.getEquipmentIds());
        }
        sessions.put(saved.getId(), saved);
        return saved;
    }
}
