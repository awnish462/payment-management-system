package com.awnish.events;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record PaymentFailedEvent(
        UUID transactionId,
        UUID userId,
        String reason
) {
}
