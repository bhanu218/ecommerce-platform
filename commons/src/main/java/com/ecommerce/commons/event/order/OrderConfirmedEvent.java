package com.ecommerce.commons.event.order;

import com.ecommerce.commons.event.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * ORDER CONFIRMED EVENT
 * =====================
 * Published when: Payment succeeds AND inventory is reserved
 * Published by: Order Service
 * Consumed by: Shipping Service, Notification Service
 *
 * FLOW:
 * -----
 * OrderCreated → InventoryReserved → PaymentSucceeded → THIS EVENT!
 *
 * EXAMPLE:
 * --------
 * {
 *   "eventType": "OrderConfirmed",
 *   "orderId": "order-789",
 *   "paymentId": "payment-123"
 * }
 */

@Data
@NoArgsConstructor
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true)
public class OrderConfirmedEvent extends BaseEvent {

    private String orderId;
    private String paymentId;

    public OrderConfirmedEvent(String orderId, String paymentId) {
        super();
        this.orderId = orderId;
        this.paymentId = paymentId;

        this.setEventType("OrderConfirmed");
        this.setAggregateId(orderId);
        this.setAggregateType("Order");
        this.setSource("order-service");
        this.ensureCorrelationId();
    }
}