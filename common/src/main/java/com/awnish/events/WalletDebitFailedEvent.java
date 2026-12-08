package com.awnish.events;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record WalletDebitFailedEvent(
        UUID transactionId,
        UUID fromWalletId,
        String reason
) {
}
