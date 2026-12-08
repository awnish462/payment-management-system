package com.awnish.events;

import java.time.Instant;
import java.util.UUID;

public record EventEnvelop<T>(
     UUID eventId,
     String eventType,        // e.g. "PaymentInitiated"
     UUID aggregateId,        // transactionId
     Instant occurredAt,
     int version,             // schema version, start at 1
    T payload){}


public static final int CURRENT_VERSION = 1;

public static <T> EventEnvelope<T> of(String eventType, UUID aggregateId, T payload) {
    return new EventEnvelope<>(
            UUID.randomUUID(), eventType, aggregateId, Instant.now(), CURRENT_VERSION, payload);
}
