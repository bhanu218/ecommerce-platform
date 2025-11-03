package com.ecommerce.commons.event.payment;

import com.ecommerce.commons.event.BaseEvent;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

/**
 * PAYMENT SUCCEEDED EVENT
 * =======================
 * Published when: Payment gateway successfully charges the card
 * Published by: Payment Service
 * Consumed by: Order Service (to confirm order)
 *
 * EXAMPLE:
 * --------
 * {
 *   "eventType": "PaymentSucceeded",
 *   "paymentId": "payment-123",
 *   "orderId": "order-789",
 *   "amount": 1059.97,
 *   "currency": "USD",
 *   "paymentMethod": "CREDIT_CARD",
 *   "transactionId": "stripe-txn-456"
 * }
 */

@Data
@NoArgsConstructor
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true)
public class PaymentSucceededEvent extends BaseEvent {

    private String paymentId;
    private String orderId;           // Which order is this for?
    private BigDecimal amount;
    private String currency;
    private String paymentMethod;     // CREDIT_CARD, DEBIT_CARD, PAYPAL, etc.
    private String transactionId;     // External payment gateway transaction ID

    public PaymentSucceededEvent(String paymentId, String orderId,
                                 BigDecimal amount, String currency,
                                 String paymentMethod, String transactionId) {
        super();
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.amount = amount;
        this.currency = currency;
        this.paymentMethod = paymentMethod;
        this.transactionId = transactionId;

        this.setEventType("PaymentSucceeded");
        this.setAggregateId(paymentId);
        this.setAggregateType("Payment");
        this.setSource("payment-service");
        this.ensureCorrelationId();
    }
}