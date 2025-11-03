package com.ecommerce.commons.constant;

/**
 * KAFKA TOPICS
 * ============
 * All Kafka topic names in one place!
 *
 * WHY?
 * ----
 * If we change a topic name, we only update it here.
 * All services will automatically use the new name!
 *
 * NAMING CONVENTION:
 * ------------------
 * Format: domain.entity.events
 * Examples:
 * - ecommerce.order.events
 * - ecommerce.payment.events
 * - ecommerce.inventory.events
 */
public final class KafkaTopics {

    // Prevent instantiation
    private KafkaTopics() {
        throw new UnsupportedOperationException("This is a utility class");
    }

    /**
     * ORDER EVENTS TOPIC
     * ------------------
     * Events: OrderCreated, OrderConfirmed, OrderCancelled, OrderShipped
     */
    public static final String ORDER_EVENTS = "ecommerce.order.events";

    /**
     * PAYMENT EVENTS TOPIC
     * --------------------
     * Events: PaymentSucceeded, PaymentFailed, PaymentRefunded
     */
    public static final String PAYMENT_EVENTS = "ecommerce.payment.events";

    /**
     * INVENTORY EVENTS TOPIC
     * ----------------------
     * Events: InventoryReserved, InventoryReleased, StockLow
     */
    public static final String INVENTORY_EVENTS = "ecommerce.inventory.events";

    /**
     * CATALOG EVENTS TOPIC
     * --------------------
     * Events: ProductCreated, ProductUpdated, ProductDeleted
     */
    public static final String CATALOG_EVENTS = "ecommerce.catalog.events";

    /**
     * SHIPPING EVENTS TOPIC
     * ---------------------
     * Events: ShipmentCreated, ShipmentDispatched, ShipmentDelivered
     */
    public static final String SHIPPING_EVENTS = "ecommerce.shipping.events";

    /**
     * NOTIFICATION EVENTS TOPIC
     * -------------------------
     * Events: EmailSent, SmsSent, PushNotificationSent
     */
    public static final String NOTIFICATION_EVENTS = "ecommerce.notification.events";
}