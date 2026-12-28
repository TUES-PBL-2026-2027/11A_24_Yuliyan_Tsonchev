package bg.tues.goldenspot.application;

import bg.tues.goldenspot.domain.location.Location;
import bg.tues.goldenspot.domain.location.LocationRepository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

class InMemoryLocationRepository implements LocationRepository {

    private final Map<Long, Location> locations = new HashMap<>();

    @Override
    public Optional<Location> findById(Long id) {
        return Optional.ofNullable(locations.get(id));
    }

    @Override
    public List<Location> findAll() {
        return List.copyOf(locations.values());
    }

    @Override
    public Location save(Location location) {
        locations.put(location.getId(), location);
        return location;
    }
}
