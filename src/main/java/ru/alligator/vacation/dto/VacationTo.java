package ru.alligator.vacation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.alligator.vacation.domain.VacationStatus;

import java.time.LocalDate;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class VacationTo {
    private UUID id;

    private UUID employeeId;

    private LocalDate startDate;

    private LocalDate endDate;

    private VacationStatus status;
}
