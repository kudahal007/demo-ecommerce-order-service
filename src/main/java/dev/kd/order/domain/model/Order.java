package dev.kd.order.domain.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public record Order(
        Long id,
        UUID externalId,
        String customerId,
        BigDecimal totalAmount,
        Status status,
        Instant createdAt,
        Instant updatedAt
) {
    public enum Status {
        PENDING,
        CONFIRMED,
        SHIPPED,
        DELIVERED,
        CANCELLED
    }

    //    Factory for new order( externalId generated here - no DB dependency)
    public static Order create(String customerId, BigDecimal totalAmount) {
        if (customerId == null || customerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be empty");
        }
        if (totalAmount == null || totalAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Total amount must be positive");
        }

        Instant now = Instant.now();
        return new Order(
                null,
                UUID.randomUUID(),
                customerId,
                totalAmount,
                Status.PENDING,
                now,
                now
        );
    }

    //    Behavior: Confirm order
    public Order confirm() {
        if (status != Status.PENDING) {
            throw new IllegalStateException("Only PENDING orders can be confirmed");
        }
        return new Order(
                id,
                externalId,
                customerId,
                totalAmount,
                Status.CONFIRMED,
                createdAt,
                Instant.now()
        );
    }

    //    Behavior: cancel order
    public Order cancel() {
        if (status == Status.SHIPPED || status == Status.DELIVERED) {
            throw new IllegalStateException("Cannot cancel shipped or delivered orders");
        }
        return new Order(
                id,
                externalId,
                customerId,
                totalAmount,
                Status.CANCELLED,
                createdAt,
                Instant.now()
        );
    }

//    Domain equality based on externalId(public identity) or technical id

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Order order = (Order) o;
        return Objects.equals(id, order.id) ||
                Objects.equals(externalId, order.externalId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, externalId);
    }
}
