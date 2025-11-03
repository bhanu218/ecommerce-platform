package com.ecommerce.commons.event.inventory;

import com.ecommerce.commons.event.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

/**
 * INVENTORY RESERVED EVENT
 * ========================
 * Published when: Stock is reserved for an order
 * Published by: Inventory Service
 * Consumed by: Payment Service (to process payment)
 *
 * EXAMPLE:
 * --------
 * {
 *   "eventType": "InventoryReserved",
 *   "reservationId": "reservation-456",
 *   "orderId": "order-789",
 *   "items": [
 *     {"sku": "LAPTOP-001", "quantity": 1},
 *     {"sku": "MOUSE-002", "quantity": 2}
 *   ]
 * }
 */

@Data
@NoArgsConstructor
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true)
public class InventoryReservedEvent extends BaseEvent {

    private String reservationId;
    private String orderId;
    private List<ReservedItem> items;

    public InventoryReservedEvent(String reservationId, String orderId,
                                  List<ReservedItem> items) {
        super();
        this.reservationId = reservationId;
        this.orderId = orderId;
        this.items = items;

        this.setEventType("InventoryReserved");
        this.setAggregateId(reservationId);
        this.setAggregateType("Inventory");
        this.setSource("inventory-service");
        this.ensureCorrelationId();
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ReservedItem {
        private String sku;
        private Integer quantity;
    }
}