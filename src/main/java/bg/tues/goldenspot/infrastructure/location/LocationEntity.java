package bg.tues.goldenspot.infrastructure.location;

import bg.tues.goldenspot.domain.location.LightCondition;
import bg.tues.goldenspot.domain.location.Location;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import java.time.Month;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Table(name = "location")
public class LocationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double latitude;
    private double longitude;

    @ManyToMany
    @JoinTable(name = "location_tag",
            joinColumns = @JoinColumn(name = "location_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id"))
    private Set<TagEntity> tags = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "location_active_month", joinColumns = @JoinColumn(name = "location_id"))
    @Column(name = "month")
    @Enumerated(EnumType.STRING)
    private Set<Month> activeMonths = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "location_light", joinColumns = @JoinColumn(name = "location_id"))
    @Column(name = "light_condition")
    @Enumerated(EnumType.STRING)
    private Set<LightCondition> lightConditions = new HashSet<>();

    protected LocationEntity() {
        // JPA needs an empty constructor
    }

    public static LocationEntity fromDomain(Location location, Set<TagEntity> tags) {
        LocationEntity entity = new LocationEntity();
        entity.id = location.getId();
        entity.name = location.getName();
        entity.latitude = location.getLatitude();
        entity.longitude = location.getLongitude();
        entity.tags = tags;
        entity.activeMonths = new HashSet<>(location.getActiveMonths());
        entity.lightConditions = new HashSet<>(location.getLightConditions());
        return entity;
    }

    public Location toDomain() {
        Set<String> tagNames = tags.stream()
                .map(tag -> tag.getName())
                .collect(Collectors.toSet());
        return new Location(id, name, latitude, longitude, tagNames, activeMonths, lightConditions);
    }
}
