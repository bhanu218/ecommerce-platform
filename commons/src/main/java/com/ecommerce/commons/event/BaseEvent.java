package com.ecommerce.commons.event;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * ============================================
 * BASE EVENT - Foundation for All Events
 * ============================================
 *
 * WHAT IS AN EVENT?
 * -----------------
 * An event is something that HAPPENED in the past.
 * Examples:
 * - "OrderCreated" → An order was created
 * - "PaymentSucceeded" → Payment was successful
 * - "InventoryReserved" → Stock was reserved
 *
 * WHY DO WE NEED EVENTS?
 * ----------------------
 * Services need to communicate! When Order Service creates an order,
 * Inventory Service needs to know about it to reserve stock.
 *
 * Events are like "post-it notes" on a message board (Kafka).
 * One service writes a note, others read it and react!
 *
 * REAL-WORLD ANALOGY:
 * ------------------
 * Think of Amazon:
 * 1. You place order → Event: "OrderCreated"
 * 2. Warehouse reserves items → Event: "InventoryReserved"
 * 3. Payment processes → Event: "PaymentSucceeded"
 * 4. Package ships → Event: "OrderShipped"
 * 5. You get email → Notification Service reads events!
 *
 * WHAT'S IN THIS CLASS?
 * --------------------
 * Every event has these fields:
 *
 * eventId         → Unique ID for this event (like a tracking number)
 * eventType       → What happened? ("OrderCreated", "PaymentSucceeded")
 * aggregateId     → ID of the thing involved (order-123, product-456)
 * aggregateType   → Type of thing ("Order", "Product", "Payment")
 * timestamp       → When did this happen?
 * correlationId   → Links related events together
 * source          → Who created this event? ("order-service")
 * metadata        → Extra info (optional)
 */

@Data                    // Lombok: Creates getters, setters, toString
@NoArgsConstructor       // Lombok: Creates empty constructor
@AllArgsConstructor      // Lombok: Creates constructor with all fields
@SuperBuilder(toBuilder = true)  // Lombok: Creates builder pattern
public abstract class BaseEvent {

    /**
     * UNIQUE EVENT ID
     * ---------------
     * Every event gets a unique ID, like a fingerprint!
     * Format: UUID (e.g., "123e4567-e89b-12d3-a456-426614174000")
     */
    private String eventId = UUID.randomUUID().toString();

    /**
     * EVENT TYPE
     * ----------
     * What kind of event is this?
     * Examples: "OrderCreated", "PaymentSucceeded", "InventoryReserved"
     */
    private String eventType;

    /**
     * AGGREGATE ID
     * ------------
     * The ID of the "thing" this event is about.
     * - For order events: order ID (e.g., "order-789")
     * - For product events: product ID (e.g., "product-123")
     * - For payment events: payment ID (e.g., "payment-456")
     */
    private String aggregateId;

    /**
     * AGGREGATE TYPE
     * --------------
     * The TYPE of thing this event is about.
     * Examples: "Order", "Product", "Payment", "User"
     */
    private String aggregateType;

    /**
     * TIMESTAMP
     * ---------
     * When did this event happen?
     * Format: ISO-8601 (e.g., "2024-01-15T10:30:00Z")
     *
     * The 'Z' means UTC time (same time everywhere in the world!)
     */
    @JsonFormat(
            shape = JsonFormat.Shape.STRING,
            pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'",
            timezone = "UTC"
    )
    private Instant timestamp = Instant.now();

    /**
     * VERSION
     * -------
     * Event schema version. If we change the event structure later,
     * we increment this number.
     *
     * Example: OrderCreatedEvent v1 has 5 fields
     *          OrderCreatedEvent v2 has 7 fields (added 2 new fields)
     *
     * This helps with backward compatibility!
     */
    private Integer version = 1;

    /**
     * CORRELATION ID
     * --------------
     * Links related events together!
     *
     * Example: One user action creates multiple events:
     *
     * User clicks "Buy Now"
     * ↓
     * OrderCreated (correlationId: abc-123)
     * ↓
     * InventoryReserved (correlationId: abc-123) ← Same ID!
     * ↓
     * PaymentProcessed (correlationId: abc-123) ← Same ID!
     *
     * This helps us trace ONE user action across ALL services!
     */
    private String correlationId;

    /**
     * SOURCE
     * ------
     * Which service created this event?
     * Examples: "order-service", "payment-service", "inventory-service"
     *
     * Helps with debugging: "Who sent this event?"
     */
    private String source;

    /**
     * METADATA
     * --------
     * Extra information (optional)
     * Like a backpack for additional data!
     *
     * Examples:
     * - User's IP address
     * - Browser type
     * - Request ID
     * - Any custom data
     */
    private Map<String, Object> metadata = new HashMap<>();

    /**
     * HELPER METHODS
     * --------------
     */

    /**
     * Check if two events are related
     * (i.e., they have the same correlationId)
     */
    public boolean isRelatedTo(BaseEvent other) {
        return this.correlationId != null &&
                this.correlationId.equals(other.getCorrelationId());
    }

    /**
     * Make sure we have a correlationId
     * If missing, create one!
     */
    public void ensureCorrelationId() {
        if (this.correlationId == null || this.correlationId.isBlank()) {
            this.correlationId = UUID.randomUUID().toString();
        }
    }

    /**
     * Add metadata
     */
    public void addMetadata(String key, Object value) {
        if (this.metadata == null) {
            this.metadata = new HashMap<>();
        }
        this.metadata.put(key, value);
    }

    /**
     * Get metadata
     */
    public Object getMetadata(String key) {
        return this.metadata != null ? this.metadata.get(key) : null;
    }

    /**
     * Readable string representation
     */
    @Override
    public String toString() {
        return String.format(
                "%s[id=%s, type=%s, aggregate=%s/%s, timestamp=%s, correlationId=%s]",
                this.getClass().getSimpleName(),
                eventId,
                eventType,
                aggregateType,
                aggregateId,
                timestamp,
                correlationId
        );
    }
}