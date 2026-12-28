package bg.tues.goldenspot.application;

import bg.tues.goldenspot.domain.location.Location;
import bg.tues.goldenspot.domain.location.LocationRepository;
import bg.tues.goldenspot.domain.location.spec.LocationSpecification;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class LocationSearchService {

    private final LocationRepository locationRepository;

    public LocationSearchService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    public List<Location> search(LocationSpecification filter) {
        return locationRepository.findAll().stream()
                .filter(location -> filter.isSatisfiedBy(location))
                .toList();
    }
}
