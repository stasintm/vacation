package ru.alligator.vacation;


import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.kafka.autoconfigure.KafkaProperties;
import ru.alligator.vacation.domain.Vacation;
import ru.alligator.vacation.domain.VacationStatus;
import ru.alligator.vacation.dto.VacationTo;
import ru.alligator.vacation.repo.VacationRepo;
import ru.alligator.vacation.service.ApprovalTask;

import java.time.Duration;
import java.time.LocalDate;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

class VacationApplicationTests extends IntegrationTestBase {

    @Autowired
    private VacationRepo repo;

    @Autowired
    private ApprovalTask approvalTask;

    @Autowired
    private KafkaProperties kafkaProperties;

    private KafkaConsumer<String, VacationTo> consumer;

    @BeforeEach
    void setUp() {
        Map<String, Object> props = new HashMap<>(kafkaProperties.buildConsumerProperties());
        props.put(ConsumerConfig.GROUP_ID_CONFIG,UUID.randomUUID().toString());
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, "org.apache.kafka.common.serialization.StringDeserializer");
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, "org.springframework.kafka.support.serializer.JsonDeserializer");
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        props.put("spring.json.trusted.packages", "*");
        consumer = new KafkaConsumer<>(props);
        consumer.subscribe(Collections.singletonList("vacation"));
        var vacation = new Vacation();
        vacation.setId(UUID.randomUUID());
        vacation.setEmployeeId(UUID.randomUUID());
        vacation.setStatus(VacationStatus.REQUEST_CREATED);
        vacation.setStartDate(LocalDate.of(2025, 12, 1));
        vacation.setEndDate(LocalDate.of(2025, 12, 14));
        repo.save(vacation);
    }

    @AfterEach
    void cleanUp() {
        repo.deleteAll();
    }


	@Test
	void test() {
        approvalTask.execute();
        var records = consumer.poll(Duration.ofSeconds(10));
        Assertions.assertEquals(1, records.count());
        var to = records.iterator().next().value();
        Assertions.assertEquals(VacationStatus.APPROVED, to.getStatus());
	}

}
