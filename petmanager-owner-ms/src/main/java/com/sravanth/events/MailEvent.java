package com.sravanth.events;

import java.time.Instant;

import com.sravanth.dto.MailDTO;

public record MailEvent(String eventId, MailDTO mailDTO, Instant instant) {
    
}
