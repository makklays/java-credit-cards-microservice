package com.techmatrix18.scheduler;

import com.techmatrix18.model.OutboxEvent;
import com.techmatrix18.repository.OutboxEventRepository;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.reactive.ReactiveKafkaProducerTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

/**
 * OutboxSender is responsible for processing unprocessed events from the outbox table and sending them to Kafka.
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @since 09.12.2026
 * @version 0.0.1
 */

@Component
public class OutboxSender {

    private static final Logger log = LoggerFactory.getLogger(OutboxSender.class);
    private final OutboxEventRepository outboxRepo;
    private final ReactiveKafkaProducerTemplate<String, String> kafkaProducer;

    public OutboxSender(OutboxEventRepository outboxRepo,ReactiveKafkaProducerTemplate<String, String> kafkaProducer) {
        this.outboxRepo = outboxRepo;
        this.kafkaProducer = kafkaProducer;
    }

    @Scheduled(fixedDelay = 1000)
    public void processOutbox() {
        outboxRepo.findUnprocessedEvents(50)
                .concatMap(this::publishAndMarkProcessed)
                .subscribe(
                        null,
                        error -> log.error("Error processing outbox batch", error)
                );
    }

    private Mono<Void> publishAndMarkProcessed(OutboxEvent event) {
        String topic = resolveTopic(event.getAggregateType());
        ProducerRecord<String, String> record = new ProducerRecord<>(topic, event.getAggregateId(), event.getPayload());

        record.headers().add("X-Event-Type", event.getEventType().getBytes(StandardCharsets.UTF_8));
        if (event.getCorrelationId() != null) {
            record.headers().add("X-Correlation-ID", event.getCorrelationId().getBytes(StandardCharsets.UTF_8));
        }

        return kafkaProducer.send(record)
                .flatMap(senderResult -> outboxRepo.markAsProcessed(event.getId(), LocalDateTime.now()))
                .doOnSuccess(updated -> log.info("[corrId={}] Outbox event {} ({}) sent to Kafka topic '{}'",
                        event.getCorrelationId(), event.getId(), event.getEventType(), topic))
                .then();
    }

    private String resolveTopic(String aggregateType) {
        return switch (aggregateType) {
            case "CreditCard" -> "credit-card-events";
            case "LoyaltyPoint" -> "loyalty-point-events";
            default -> "general-domain-events";
        };
    }
}

