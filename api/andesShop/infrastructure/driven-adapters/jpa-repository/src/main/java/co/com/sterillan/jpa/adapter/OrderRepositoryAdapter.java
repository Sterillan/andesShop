package co.com.sterillan.jpa.adapter;

import co.com.sterillan.jpa.entity.OrderEntity;
import co.com.sterillan.jpa.mapper.OrderMapper;
import co.com.sterillan.jpa.repository.OrderJpaRepository;
import co.com.sterillan.model.enums.OrderStatus;
import co.com.sterillan.model.order.Order;
import co.com.sterillan.model.order.OrderId;
import co.com.sterillan.model.port.OrderRepository;
import co.com.sterillan.model.valueobject.UserId;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class OrderRepositoryAdapter implements OrderRepository {
    
    private final OrderJpaRepository orderJpaRepository;
    private final OrderMapper orderMapper;
    
    public OrderRepositoryAdapter(OrderJpaRepository orderJpaRepository, OrderMapper orderMapper) {
        this.orderJpaRepository = orderJpaRepository;
        this.orderMapper = orderMapper;
    }
    
    @Override
    public Order save(Order order) {
        var entity = orderMapper.toCompleteEntity(order);
        var savedEntity = orderJpaRepository.save(entity);
        return orderMapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Order> findById(OrderId id) {
        return orderJpaRepository.findById(id.getValue())
            .map(orderMapper::toDomain);
    }
    
    @Override
    public List<Order> findByCustomerId(UserId customerId) {
        return orderJpaRepository.findByCustomerIdOrderByCreatedAtDesc(customerId.getValue())
            .stream()
            .map(orderMapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Order> findByCustomerIdAndStatus(UserId customerId, OrderStatus status) {
        OrderEntity.OrderStatus entityStatus = OrderEntity.OrderStatus.valueOf(status.name());
        return orderJpaRepository.findByCustomerIdAndStatus(customerId.getValue(), entityStatus)
            .stream()
            .map(orderMapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Order> findByStatus(OrderStatus status) {
        OrderEntity.OrderStatus entityStatus = OrderEntity.OrderStatus.valueOf(status.name());
        return orderJpaRepository.findByStatus(entityStatus)
            .stream()
            .map(orderMapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Order> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate) {
        return orderJpaRepository.findByCreatedAtBetween(startDate, endDate)
            .stream()
            .map(orderMapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public void deleteById(OrderId id) {
        orderJpaRepository.deleteById(id.getValue());
    }
    
    @Override
    public boolean existsById(OrderId id) {
        return orderJpaRepository.existsById(id.getValue());
    }
}