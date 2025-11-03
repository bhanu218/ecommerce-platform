package com.ecommerce.commons.event.order;

import com.ecommerce.commons.event.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * ORDER CANCELLED EVENT
 * =====================
 * Published when: Payment fails OR user cancels OR inventory unavailable
 * Published by: Order Service
 * Consumed by: Inventory Service (to release stock), Notification Service
 *
 * FLOW (Sad Path):
 * ----------------
 * OrderCreated → InventoryReserved → PaymentFailed → THIS EVENT!
 *
 * EXAMPLE:
 * --------
 * {
 *   "eventType": "OrderCancelled",
 *   "orderId": "order-789",
 *   "reason": "Payment failed - card declined"
 * }
 */

@Data
@NoArgsConstructor
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true)
public class OrderCancelledEvent extends BaseEvent {

    private String orderId;
    private String reason;  // Why was it cancelled?

    public OrderCancelledEvent(String orderId, String reason) {
        super();
        this.orderId = orderId;
        this.reason = reason;

        this.setEventType("OrderCancelled");
        this.setAggregateId(orderId);
        this.setAggregateType("Order");
        this.setSource("order-service");
        this.ensureCorrelationId();
    }
}