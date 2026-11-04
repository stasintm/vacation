package ru.alligator.vacation.validation;

import org.springframework.stereotype.Component;
import ru.alligator.vacation.dto.VacationTo;

import java.time.LocalDate;

@Component
public class PeriodVacationValidator implements VacationValidator {

    @Override
    public void validate(VacationTo to, int balance) {
        if (to.getStartDate().isBefore(LocalDate.now().minusDays(2))) {
            throw new VacationValidationException("Отпуск нужно заказывать за 3 дня до начала отпуска!");
        }
        if (!to.getStartDate().isBefore(to.getEndDate())) {
            throw new VacationValidationException("Дата начала отпуска должна быть меньше даты окончания!");
        }
    }
}
