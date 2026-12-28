package bg.tues.goldenspot.infrastructure.location;

import bg.tues.goldenspot.domain.location.Location;
import bg.tues.goldenspot.domain.location.LocationRepository;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.springframework.stereotype.Repository;

@Repository
public class PostgresLocationRepository implements LocationRepository {

    private final LocationJpaRepository locationJpaRepository;
    private final TagJpaRepository tagJpaRepository;

    public PostgresLocationRepository(LocationJpaRepository locationJpaRepository,
                                      TagJpaRepository tagJpaRepository) {
        this.locationJpaRepository = locationJpaRepository;
        this.tagJpaRepository = tagJpaRepository;
    }

    @Override
    public Optional<Location> findById(Long id) {
        return locationJpaRepository.findById(id).map(entity -> entity.toDomain());
    }

    @Override
    public List<Location> findAll() {
        return locationJpaRepository.findAll().stream()
                .map(entity -> entity.toDomain())
                .toList();
    }

    @Override
    public Location save(Location location) {
        Set<TagEntity> tags = new HashSet<>();
        for (String name : location.getTags()) {
            tags.add(findOrCreateTag(name));
        }
        LocationEntity saved = locationJpaRepository.save(LocationEntity.fromDomain(location, tags));
        return saved.toDomain();
    }

    private TagEntity findOrCreateTag(String name) {
        return tagJpaRepository.findByName(name)
                .orElseGet(() -> tagJpaRepository.save(new TagEntity(name)));
    }
}
