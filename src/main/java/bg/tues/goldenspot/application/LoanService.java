package bg.tues.goldenspot.application;

import bg.tues.goldenspot.domain.NotFoundException;
import bg.tues.goldenspot.domain.equipment.Equipment;
import bg.tues.goldenspot.domain.equipment.EquipmentRepository;
import bg.tues.goldenspot.domain.loan.Loan;
import bg.tues.goldenspot.domain.loan.LoanRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class LoanService {

    private final EquipmentRepository equipmentRepository;
    private final LoanRepository loanRepository;

    public LoanService(EquipmentRepository equipmentRepository, LoanRepository loanRepository) {
        this.equipmentRepository = equipmentRepository;
        this.loanRepository = loanRepository;
    }

    public Loan lend(Long equipmentId, String borrower, LocalDate today, LocalDate dueDate) {
        Equipment equipment = findEquipment(equipmentId);
        Loan loan = new Loan(equipmentId, borrower, today, dueDate);

        equipment.rentOut();

        equipmentRepository.save(equipment);
        return loanRepository.save(loan);
    }

    public Loan returnLoan(Long loanId, LocalDate today) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new NotFoundException("Loan", loanId));
        Equipment equipment = findEquipment(loan.getEquipmentId());

        loan.markReturned(today);
        equipment.returnFromRent();

        equipmentRepository.save(equipment);
        return loanRepository.save(loan);
    }

    public List<Loan> findOverdue(LocalDate today) {
        return loanRepository.findOpen().stream()
                .filter(loan -> loan.isOverdue(today))
                .toList();
    }

    private Equipment findEquipment(Long id) {
        return equipmentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Equipment", id));
    }
}
