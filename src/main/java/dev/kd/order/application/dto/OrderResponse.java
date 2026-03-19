package dev.kd.order.application.dto;

import dev.kd.order.domain.model.Order;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record OrderResponse(
        UUID externalId,
        String customerId,
        BigDecimal totalAmount,
        Order.Status status,
        Instant createdAt
) {
    public static OrderResponse from(Order order) {
        return new OrderResponse(
                order.externalId(),
                order.customerId(),
                order.totalAmount(),
                order.status(),
                order.createdAt()
        );
    }
}
