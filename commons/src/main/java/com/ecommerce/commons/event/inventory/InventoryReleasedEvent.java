package com.ecommerce.commons.event.inventory;

import com.ecommerce.commons.event.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * INVENTORY RELEASED EVENT
 * ========================
 * Published when: Reserved stock is released (order cancelled)
 * Published by: Inventory Service
 * Consumed by: Analytics Service (for tracking)
 *
 * EXAMPLE:
 * --------
 * {
 *   "eventType": "InventoryReleased",
 *   "reservationId": "reservation-456",
 *   "orderId": "order-789",
 *   "reason": "Order cancelled - payment failed"
 * }
 */

@Data
@NoArgsConstructor
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true)
public class InventoryReleasedEvent extends BaseEvent {

    private String reservationId;
    private String orderId;
    private String reason;

    public InventoryReleasedEvent(String reservationId, String orderId, String reason) {
        super();
        this.reservationId = reservationId;
        this.orderId = orderId;
        this.reason = reason;

        this.setEventType("InventoryReleased");
        this.setAggregateId(reservationId);
        this.setAggregateType("Inventory");
        this.setSource("inventory-service");
        this.ensureCorrelationId();
    }
}