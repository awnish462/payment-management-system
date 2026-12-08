package com.awnish.events;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record WalletRefundedEvent(
        UUID transactionId,
        UUID fromWalletId,
        long amountMinor,
        String currency
) {
}
