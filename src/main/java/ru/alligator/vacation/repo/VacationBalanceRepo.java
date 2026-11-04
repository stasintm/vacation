package ru.alligator.vacation.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.alligator.vacation.domain.VacationBalance;

import java.util.UUID;

public interface VacationBalanceRepo extends JpaRepository<VacationBalance, UUID> {
}
