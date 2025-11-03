package com.ecommerce.commons.event.payment;

import com.ecommerce.commons.event.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * PAYMENT FAILED EVENT
 * ====================
 * Published when: Payment gateway declines the charge
 * Published by: Payment Service
 * Consumed by: Order Service (to cancel order), Inventory Service (to release stock)
 *
 * EXAMPLE:
 * --------
 * {
 *   "eventType": "PaymentFailed",
 *   "paymentId": "payment-123",
 *   "orderId": "order-789",
 *   "reason": "Card declined - insufficient funds"
 * }
 */

@Data
@NoArgsConstructor
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true)
public class PaymentFailedEvent extends BaseEvent {

    private String paymentId;
    private String orderId;
    private String reason;           // Why did it fail?
    private String errorCode;        // E.g., "INSUFFICIENT_FUNDS", "INVALID_CARD"

    public PaymentFailedEvent(String paymentId, String orderId,
                              String reason, String errorCode) {
        super();
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.reason = reason;
        this.errorCode = errorCode;

        this.setEventType("PaymentFailed");
        this.setAggregateId(paymentId);
        this.setAggregateType("Payment");
        this.setSource("payment-service");
        this.ensureCorrelationId();
    }
}