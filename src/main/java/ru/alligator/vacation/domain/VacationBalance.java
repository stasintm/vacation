package ru.alligator.vacation.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.UUID;

@Data
@Entity
public class VacationBalance {
    @Id
    private UUID employeeId;

    private Integer balance;
}
