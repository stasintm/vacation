package ru.alligator.vacation.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.alligator.vacation.domain.Vacation;
import ru.alligator.vacation.domain.VacationStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface VacationRepo extends JpaRepository<Vacation, UUID> {
    List<Vacation> findAllByEmployeeIdAndStartDateAfterOrderByStartDate(UUID employeeId, LocalDate startDate);

    List<Vacation> findAllByStatus(VacationStatus status);
}
