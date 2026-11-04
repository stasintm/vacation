package ru.alligator.vacation.validation;

import org.springframework.stereotype.Component;
import ru.alligator.vacation.dto.VacationTo;

import java.time.temporal.ChronoUnit;

@Component
public class BalanceVacationValidator implements VacationValidator {

    @Override
    public void validate(VacationTo to, int balance) {
        if (ChronoUnit.DAYS.between(to.getStartDate(), to.getEndDate()) + 1 > balance) {
            throw new VacationValidationException("Остаток дней меньше длины отпуска!");
        }
    }
}
