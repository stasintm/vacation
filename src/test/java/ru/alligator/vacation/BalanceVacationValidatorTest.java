package ru.alligator.vacation;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.alligator.vacation.dto.VacationTo;
import ru.alligator.vacation.validation.BalanceVacationValidator;
import ru.alligator.vacation.validation.VacationValidationException;

import java.time.LocalDate;

public class BalanceVacationValidatorTest {

    @DisplayName("Позитивный тест валидатора BalanceVacationValidator")
    @Test
    void testPositiveCase() {
        var validator = new BalanceVacationValidator();
        var to = new VacationTo();
        to.setStartDate(LocalDate.of(2025, 12, 1));
        to.setEndDate(LocalDate.of(2025, 12, 14));
        Assertions.assertDoesNotThrow(() -> validator.validate(to, 14));
    }

    @Test
    void testNegativeCase() {
        var validator = new BalanceVacationValidator();
        var to = new VacationTo();
        to.setStartDate(LocalDate.of(2025, 12, 1));
        to.setEndDate(LocalDate.of(2025, 12, 14));
        Assertions.assertThrows(VacationValidationException.class, () -> validator.validate(to, 13));
    }



}
