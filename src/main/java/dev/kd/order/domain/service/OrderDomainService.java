package dev.kd.order.domain.service;

import dev.kd.order.domain.model.Order;

import java.math.BigDecimal;
import java.time.Instant;

public class OrderDomainService {
    public Order createNewOrder(String customerId, BigDecimal totalAmount) {
        return Order.create(customerId, totalAmount);
    }

    public Order applyDiscount(Order order, BigDecimal discountPercentage) {
        if (discountPercentage == null ||
                discountPercentage.compareTo(BigDecimal.ZERO) <= 0 ||
                discountPercentage.compareTo(new BigDecimal("50")) > 0) {
            throw new IllegalArgumentException("Discount must be between 0% and 50%");
        }
        BigDecimal discountAmount = order.totalAmount()
                .multiply(discountPercentage).divide(new BigDecimal("100"), 2, BigDecimal.ROUND_HALF_UP);
        BigDecimal newTotal = order.totalAmount().subtract(discountAmount);

        return new Order(
                order.id(),
                order.externalId(),
                order.customerId(),
                newTotal,
                order.status(),
                order.createdAt(),
                Instant.now()
        );
    }

    public Order applyBulkDiscountIfEligible(Order order, int itemCount) {
        if (itemCount >= 10) {
            BigDecimal bulkDiscount = new BigDecimal("10");
            return applyDiscount(order, bulkDiscount);
        }
        return order;
    }
}
