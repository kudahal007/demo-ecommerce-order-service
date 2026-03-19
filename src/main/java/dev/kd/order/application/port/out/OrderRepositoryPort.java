package dev.kd.order.application.port.out;

import dev.kd.order.domain.model.Order;

import java.util.Optional;
import java.util.UUID;

public interface OrderRepositoryPort {
    Order save(Order order);

    Optional<Order> findById(Long id);

    Optional<Order> findByExternalId(UUID externalId);
}
