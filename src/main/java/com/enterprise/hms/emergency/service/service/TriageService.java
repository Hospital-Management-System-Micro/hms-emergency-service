package com.enterprise.hms.emergency.service.service;

import com.enterprise.hms.emergency.service.domain.entity.Triage;
import com.enterprise.hms.emergency.service.repository.TriageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TriageService {

    private final TriageRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Transactional
    public Triage create(Triage entity) {
        log.info("Creating new {}", "Triage");
        Triage saved = repository.save(entity);
        
        // Publish state-change event to Kafka (Eventual Consistency / Outbox pattern approach)
        kafkaTemplate.send("triage-events", saved.getId().toString(), saved);
        return saved;
    }

    @Transactional(readOnly = true)
    public List<Triage> getAllActive() {
        return repository.findByStatus("ACTIVE");
    }
}
