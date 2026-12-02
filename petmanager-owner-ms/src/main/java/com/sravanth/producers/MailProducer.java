package com.sravanth.producers;

import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.sravanth.dto.MailDTO;
import com.sravanth.events.MailEvent;

import lombok.RequiredArgsConstructor;

@Component 
@RequiredArgsConstructor 
public class MailProducer {

    private final KafkaTemplate<String, MailEvent> kafkaTemplate;
    @Value ("${app.kafka.topic.mail-events}")
    private String mailTOpic;

    public String publishEvent(MailDTO mailDTO){
        MailEvent mailEvent = new MailEvent(UUID.randomUUID().toString(), mailDTO, Instant.now());
        kafkaTemplate.send(mailTOpic, mailEvent.eventId(), mailEvent);
        return mailEvent.eventId();
    }

}
