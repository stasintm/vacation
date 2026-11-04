package ru.alligator.vacation.validation;

import ru.alligator.vacation.dto.VacationTo;

public interface VacationValidator {
    void validate(VacationTo to, int balance);
}
