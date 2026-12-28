package bg.tues.goldenspot.application;

import bg.tues.goldenspot.domain.NotFoundException;
import bg.tues.goldenspot.domain.equipment.Equipment;
import bg.tues.goldenspot.domain.equipment.EquipmentRepository;
import bg.tues.goldenspot.domain.location.LocationRepository;
import bg.tues.goldenspot.domain.session.ShootSession;
import bg.tues.goldenspot.domain.session.ShootSessionRepository;
import java.time.LocalDate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ShootSessionService {

    private final ShootSessionRepository sessionRepository;
    private final LocationRepository locationRepository;
    private final EquipmentRepository equipmentRepository;

    public ShootSessionService(ShootSessionRepository sessionRepository,
                               LocationRepository locationRepository,
                               EquipmentRepository equipmentRepository) {
        this.sessionRepository = sessionRepository;
        this.locationRepository = locationRepository;
        this.equipmentRepository = equipmentRepository;
    }

    public ShootSession plan(Long locationId, LocalDate date) {
        if (locationRepository.findById(locationId).isEmpty()) {
            throw new NotFoundException("Location", locationId);
        }
        return sessionRepository.save(new ShootSession(locationId, date));
    }

    public ShootSession packEquipment(Long sessionId, Long equipmentId) {
        ShootSession session = findSession(sessionId);
        Equipment equipment = findEquipment(equipmentId);

        equipment.pack();
        session.addEquipment(equipmentId);

        equipmentRepository.save(equipment);
        return sessionRepository.save(session);
    }

    public ShootSession unpackEquipment(Long sessionId, Long equipmentId) {
        ShootSession session = findSession(sessionId);
        if (!session.getEquipmentIds().contains(equipmentId)) {
            throw new NotFoundException("Equipment in this session", equipmentId);
        }
        Equipment equipment = findEquipment(equipmentId);

        equipment.unpack();
        session.removeEquipment(equipmentId);

        equipmentRepository.save(equipment);
        return sessionRepository.save(session);
    }

    private ShootSession findSession(Long id) {
        return sessionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Session", id));
    }

    private Equipment findEquipment(Long id) {
        return equipmentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Equipment", id));
    }
}
