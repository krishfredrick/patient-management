package com.example.analyticsservice.kafka;

import com.google.protobuf.InvalidProtocolBufferException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import patient.events.PatientEvents;

@Service
public class KafkaConsumer {

    private static final Logger log = LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener(topics = {"patient"}, groupId = "analytic-service")
    public void consumeEvent(byte[] event) {
        try {
            PatientEvents events = PatientEvents.parseFrom(event);
            // ... perform any business related to analytics here
            log.info("Received patient event: {}", events.toBuilder());
        } catch (InvalidProtocolBufferException e) {
            log.error("Error while deserializing event {} ", e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
