package com.awnish.events;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record PaymentInitiatedEvent(
        UUID transactionId,
        UUID userId,
        UUID fromWalletId,
        UUID toWalletId,
        long amountMinor,
        String currency
) {}
