package ru.alligator.vacation.api;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.alligator.vacation.dto.VacationTo;
import ru.alligator.vacation.service.VacationService;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/vacations")
public class VacationController {

    private final VacationService vacationService;

    @GetMapping
    List<VacationTo> getVacationsByEmployeeId(@RequestParam UUID employeeId) {
        return vacationService.getVacationsByEmployeeId(employeeId);
    }

    @PostMapping
    VacationTo createVacation(@RequestBody VacationTo to) {
        return vacationService.createVacation(to);
    }
}
