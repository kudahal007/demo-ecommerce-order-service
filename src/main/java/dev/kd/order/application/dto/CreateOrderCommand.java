package dev.kd.order.application.dto;

import java.math.BigDecimal;

public record CreateOrderCommand(
        String customerId,
        BigDecimal totalAmount
) {
}
