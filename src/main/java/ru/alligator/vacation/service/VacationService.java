package ru.alligator.vacation.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.alligator.vacation.domain.Vacation;
import ru.alligator.vacation.domain.VacationBalance;
import ru.alligator.vacation.domain.VacationStatus;
import ru.alligator.vacation.dto.VacationTo;
import ru.alligator.vacation.repo.VacationBalanceRepo;
import ru.alligator.vacation.repo.VacationRepo;
import ru.alligator.vacation.validation.VacationValidator;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class VacationService {
    private final VacationRepo repo;
    private final VacationBalanceRepo balanceRepo;
    private final ModelMapper mapper;
    private final List<VacationValidator> validators;
    private final Integer annualIncrement;

    public VacationService(VacationRepo repo,
                           VacationBalanceRepo balanceRepo,
                           ModelMapper mapper,
                           List<VacationValidator> validators,
                           @Value("${vacation.annual-increment}") Integer annualIncrement) {
        this.repo = repo;
        this.balanceRepo = balanceRepo;
        this.mapper = mapper;
        this.validators = validators;
        this.annualIncrement = annualIncrement;
    }

    @Transactional
    public VacationTo createVacation(VacationTo to) {
        var employeeId = to.getEmployeeId();
        var balance = balanceRepo.findById(employeeId).orElseGet(() -> {
            var vacationBalance = new VacationBalance();
            vacationBalance.setEmployeeId(employeeId);
            vacationBalance.setBalance(annualIncrement);
            return balanceRepo.save(vacationBalance);
        });

        validators.forEach(validator -> validator.validate(to, balance.getBalance()));

        var vacation = mapper.map(to, Vacation.class);
        vacation.setId(UUID.randomUUID());
        vacation.setStatus(VacationStatus.REQUEST_CREATED);

        var newBalanceValue = (int)(balance.getBalance()
            - ChronoUnit.DAYS.between(vacation.getStartDate(), vacation.getEndDate()) - 1);
        balance.setBalance(newBalanceValue);
        balanceRepo.save(balance);

        vacation = repo.save(vacation);
        return mapper.map(vacation, VacationTo.class);
    }

    @Transactional(readOnly = true)
    public List<VacationTo> getVacationsByEmployeeId(UUID employeeId) {
        return repo.findAllByEmployeeIdAndStartDateAfterOrderByStartDate(employeeId, LocalDate.now())
            .stream().map(vacation -> mapper.map(vacation, VacationTo.class))
            .collect(Collectors.toList());
    }


}
