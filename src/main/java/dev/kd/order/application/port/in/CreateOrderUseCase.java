package dev.kd.order.application.port.in;

import dev.kd.order.application.dto.CreateOrderCommand;
import dev.kd.order.application.dto.OrderResponse;

public interface CreateOrderUseCase {
    OrderResponse createOrder(CreateOrderCommand command);
}
