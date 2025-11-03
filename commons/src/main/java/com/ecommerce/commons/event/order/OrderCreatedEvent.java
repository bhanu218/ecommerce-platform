package com.ecommerce.commons.event.order;

import com.ecommerce.commons.event.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.List;

/**
 * ORDER CREATED EVENT
 * ===================
 * Published when: A customer places an order
 * Published by: Order Service
 * Consumed by: Inventory Service, Payment Service, Notification Service
 *
 * FLOW:
 * -----
 * Customer clicks "Place Order"
 *   ↓
 * Order Service creates order in database
 *   ↓
 * Order Service publishes THIS event to Kafka
 *   ↓
 * Other services read it and react!
 *
 * EXAMPLE:
 * --------
 * {
 *   "eventType": "OrderCreated",
 *   "orderId": "order-789",
 *   "userId": "user-456",
 *   "items": [
 *     {"sku": "LAPTOP-001", "quantity": 1, "price": 999.99},
 *     {"sku": "MOUSE-002", "quantity": 2, "price": 29.99}
 *   ],
 *   "totalAmount": 1059.97,
 *   "currency": "USD",
 *   "shippingAddress": {...}
 * }
 */

@Data
@NoArgsConstructor
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true)  // Include parent class fields in equals/hashCode
public class OrderCreatedEvent extends BaseEvent {

    /**
     * The order ID
     * T..nj              nnhis should match aggregateId in BaseEvent!
     */
    private String orderId;

    /**
     * Who placed this order?
     */
    private String userId;

    /**
     * What items are in this order?
     */
    private List<OrderItem> items;

    /**
     * How much is the total?
     */
    private BigDecimal totalAmount;

    /**
     * What currency?
     * Examples: "USD", "EUR", "INR"
     */
    private String currency;

    /**
     * Where to ship?
     */
    private ShippingAddress shippingAddress;

    /**
     * Constructor that auto-fills parent fields
     */
    public OrderCreatedEvent(String orderId, String userId, List<OrderItem> items,
                             BigDecimal totalAmount, String currency,
                             ShippingAddress shippingAddress) {
        super();
        this.orderId = orderId;
        this.userId = userId;
        this.items = items;
        this.totalAmount = totalAmount;
        this.currency = currency;
        this.shippingAddress = shippingAddress;

        // Auto-fill parent fields
        this.setEventType("OrderCreated");
        this.setAggregateId(orderId);
        this.setAggregateType("Order");
        this.setSource("order-service");
        this.ensureCorrelationId();
    }

    /**
     * INNER CLASS: Order Item
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderItem {
        private String sku;           // Product code (e.g., "LAPTOP-001")
        private Integer quantity;      // How many?
        private BigDecimal price;      // Price per item
    }

    /**
     * INNER CLASS: Shipping Address
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ShippingAddress {
        private String street;
        private String city;
        private String state;
        private String zipCode;
        private String country;
    }
}