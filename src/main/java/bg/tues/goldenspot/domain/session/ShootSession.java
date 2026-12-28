package bg.tues.goldenspot.domain.session;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class ShootSession {

    private final Long id;
    private final Long locationId;
    private final LocalDate date;
    private final Set<Long> equipmentIds;

    public ShootSession(Long locationId, LocalDate date) {
        this(null, locationId, date, Set.of());
    }

    public ShootSession(Long id, Long locationId, LocalDate date, Set<Long> equipmentIds) {
        if (locationId == null) {
            throw new IllegalArgumentException("Location is required");
        }
        if (date == null) {
            throw new IllegalArgumentException("Date is required");
        }
        this.id = id;
        this.locationId = locationId;
        this.date = date;
        this.equipmentIds = new HashSet<>(equipmentIds);
    }

    public void addEquipment(Long equipmentId) {
        equipmentIds.add(equipmentId);
    }

    public void removeEquipment(Long equipmentId) {
        equipmentIds.remove(equipmentId);
    }

    public Long getId() {
        return id;
    }

    public Long getLocationId() {
        return locationId;
    }

    public LocalDate getDate() {
        return date;
    }

    public Set<Long> getEquipmentIds() {
        return Set.copyOf(equipmentIds);
    }
}
