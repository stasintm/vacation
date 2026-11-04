package ru.alligator.vacation.validation;

import jakarta.validation.ValidationException;

public class VacationValidationException extends ValidationException {
    public VacationValidationException(String message) {
        super(message);
    }
}
