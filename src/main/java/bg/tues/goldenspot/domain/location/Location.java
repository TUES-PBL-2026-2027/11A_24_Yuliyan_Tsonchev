package bg.tues.goldenspot.domain.location;

import java.time.Month;
import java.util.Set;

public class Location {

    private final Long id;
    private final String name;
    private final double latitude;
    private final double longitude;
    private final Set<String> tags;
    private final Set<Month> activeMonths;
    private final Set<LightCondition> lightConditions;

    public Location(Long id, String name, double latitude, double longitude,
                    Set<String> tags, Set<Month> activeMonths,
                    Set<LightCondition> lightConditions) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Location name is required");
        }
        if (latitude < -90 || latitude > 90) {
            throw new IllegalArgumentException("Latitude must be between -90 and 90");
        }
        if (longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException("Longitude must be between -180 and 180");
        }
        this.id = id;
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.tags = Set.copyOf(tags);
        this.activeMonths = Set.copyOf(activeMonths);
        this.lightConditions = Set.copyOf(lightConditions);
    }

    public boolean hasTag(String tag) {
        return tags.contains(tag);
    }

    public boolean isActiveIn(Month month) {
        return activeMonths.contains(month);
    }

    public boolean hasLight(LightCondition light) {
        return lightConditions.contains(light);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public Set<String> getTags() {
        return tags;
    }

    public Set<Month> getActiveMonths() {
        return activeMonths;
    }

    public Set<LightCondition> getLightConditions() {
        return lightConditions;
    }
}