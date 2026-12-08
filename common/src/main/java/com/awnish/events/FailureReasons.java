package com.awnish.events;

public final class FailureReasons {
    private FailureReasons() {}

    public static final String INSUFFICIENT_FUNDS = "INSUFFICIENT_FUNDS";
    public static final String SENDER_WALLET_UNAVAILABLE = "SENDER_WALLET_UNAVAILABLE";
    public static final String RECEIVER_WALLET_UNAVAILABLE = "RECEIVER_WALLET_UNAVAILABLE";
    public static final String CREDIT_FAILED_REFUNDED = "CREDIT_FAILED_REFUNDED";
}
