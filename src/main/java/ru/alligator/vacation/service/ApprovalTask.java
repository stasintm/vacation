package ru.alligator.vacation.service;

import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import ru.alligator.vacation.domain.VacationStatus;
import ru.alligator.vacation.dto.VacationTo;
import ru.alligator.vacation.repo.VacationRepo;

@Slf4j
@Service
public class ApprovalTask {

    private final ModelMapper modelMapper;
    private final KafkaTemplate<String, VacationTo> kafkaTemplate;
    private final VacationRepo repo;
    private final String topic;

    public ApprovalTask(ModelMapper modelMapper,
                        KafkaTemplate<String, VacationTo> kafkaTemplate,
                        VacationRepo repo,
                        @Value("${spring.kafka.producer.topic}") String topic) {
        this.modelMapper = modelMapper;
        this.kafkaTemplate = kafkaTemplate;
        this.repo = repo;
        this.topic = topic;
    }

    @Scheduled(cron = "0 * * * * *")
    public void execute() {
        log.info("ApprovalTask started");
        //todo: так делать плохо, приведено для упрощения в демонстрационных целях
        repo.findAllByStatus(VacationStatus.REQUEST_CREATED).forEach(vacation -> {
            vacation.setStatus(VacationStatus.APPROVED);
            repo.save(vacation);
            kafkaTemplate.send(topic, modelMapper.map(vacation, VacationTo.class));
        });

    }
}
