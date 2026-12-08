package com.awnish.events.topic;

public final class Topics {

    private Topics() {}

    public static final String PAYMENT_INITIATED   = "payment.initiated";
    public static final String WALLET_DEBITED      = "wallet.debited";
    public static final String WALLET_DEBIT_FAILED = "wallet.debit-failed";
    public static final String WALLET_CREDITED     = "wallet.credited";
    public static final String WALLET_CREDIT_FAILED = "wallet.credit-failed";
    public static final String WALLET_REFUNDED     = "wallet.refunded";
    public static final String PAYMENT_COMPLETED   = "payment.completed";
    public static final String PAYMENT_FAILED      = "payment.failed";
}
