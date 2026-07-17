package com.enterprise.hms.emergency.service.service;

import com.enterprise.hms.emergency.service.domain.entity.EmergencyQueue;
import com.enterprise.hms.emergency.service.repository.EmergencyQueueRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmergencyQueueService {

    private final EmergencyQueueRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Transactional
    public EmergencyQueue create(EmergencyQueue entity) {
        log.info("Creating new {}", "EmergencyQueue");
        EmergencyQueue saved = repository.save(entity);
        
        // Publish state-change event to Kafka (Eventual Consistency / Outbox pattern approach)
        kafkaTemplate.send("emergencyqueue-events", saved.getId().toString(), saved);
        return saved;
    }

    @Transactional(readOnly = true)
    public List<EmergencyQueue> getAllActive() {
        return repository.findByStatus("ACTIVE");
    }
}
