package com.awnish.events;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record WalletCreditedEvent(
        UUID transactionId,
        UUID toWalletId,
        long amountMinor,
        String currency
) {
}
