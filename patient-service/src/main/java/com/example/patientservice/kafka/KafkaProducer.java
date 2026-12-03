package com.example.patientservice.kafka;

import com.example.patientservice.model.Patient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import patient.events.PatientEvents;

@Slf4j
@Service
public class KafkaProducer {

    private final KafkaTemplate<String, byte[]> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, byte[]> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sentEvent(Patient patient){
        try {
            PatientEvents event = PatientEvents.newBuilder().setPatientId(patient.getId().toString())
                    .setName(patient.getName())
                    .setEmail(patient.getEmail())
                    .setEventType("PATIENT_CREATED")
                    .build();

            kafkaTemplate.send("patient", event.toByteArray());
        } catch (Exception e) {
            log.error("Failed to send event to patient with error: {} ", e.getMessage());
            throw new RuntimeException(e);
        }


    }
}
