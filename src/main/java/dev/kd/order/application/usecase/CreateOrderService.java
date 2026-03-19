package dev.kd.order.application.usecase;

import dev.kd.order.application.dto.CreateOrderCommand;
import dev.kd.order.application.dto.OrderResponse;
import dev.kd.order.application.port.in.CreateOrderUseCase;
import dev.kd.order.application.port.out.OrderRepositoryPort;
import dev.kd.order.domain.model.Order;
import dev.kd.order.domain.service.OrderDomainService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CreateOrderService implements CreateOrderUseCase {
    private final OrderRepositoryPort repositoryPort;
    private final OrderDomainService domainService;
    @Override
    public OrderResponse createOrder(CreateOrderCommand command) {
//        Create domain entity
        Order newOrder = domainService.createNewOrder(
               command.customerId(),
                command.totalAmount()
        );
//        Save via outbound port (adapter will handle persistence)
        Order savedOrder = repositoryPort.save(newOrder);

//        Return DTO (no domain leakage to outside world)

        return OrderResponse.from(savedOrder);
    }
}
