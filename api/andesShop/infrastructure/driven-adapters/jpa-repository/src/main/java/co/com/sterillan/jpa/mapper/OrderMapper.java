package co.com.sterillan.jpa.mapper;

import co.com.sterillan.jpa.entity.OrderEntity;
import co.com.sterillan.jpa.entity.OrderItemEntity;
import co.com.sterillan.model.enums.OrderStatus;
import co.com.sterillan.model.order.Order;
import co.com.sterillan.model.order.OrderId;
import co.com.sterillan.model.order.OrderItem;
import co.com.sterillan.model.product.ProductId;
import co.com.sterillan.model.valueobject.Money;
import co.com.sterillan.model.valueobject.UserId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    
    OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);
    
    @Mapping(target = "id", source = "id.value")
    @Mapping(target = "customerId", source = "customerId.value")
    @Mapping(target = "totalAmount", source = "totalAmount.amount")
    @Mapping(target = "currency", source = "totalAmount.currency")
    @Mapping(target = "items", ignore = true) // Handle separately to maintain bidirectional relationship
    OrderEntity toEntity(Order order);
    
    @Mapping(target = "productId", source = "productId.value")
    @Mapping(target = "unitPrice", source = "unitPrice.amount")
    @Mapping(target = "currency", source = "unitPrice.currency")
    @Mapping(target = "totalPrice", source = "totalPrice.amount")
    @Mapping(target = "order", ignore = true) // Set by parent
    OrderItemEntity toOrderItemEntity(OrderItem orderItem);
    
    default Order toDomain(OrderEntity entity) {
        if (entity == null) return null;
        
        List<OrderItem> orderItems = entity.getItems().stream()
            .map(this::toOrderItemDomain)
            .collect(Collectors.toList());
        
        return new Order(
            new OrderId(entity.getId()),
            new UserId(entity.getCustomerId()),
            orderItems,
            entity.getShippingAddress()
        );
    }
    
    default OrderItem toOrderItemDomain(OrderItemEntity entity) {
        if (entity == null) return null;
        
        Money unitPrice = new Money(entity.getUnitPrice(), entity.getCurrency());
        
        return new OrderItem(
            new ProductId(entity.getProductId()),
            entity.getProductName(),
            unitPrice,
            entity.getQuantity()
        );
    }
    
    // Convert complete order with items
    default OrderEntity toCompleteEntity(Order order) {
        OrderEntity entity = toEntity(order);
        if (entity != null && order.getItems() != null) {
            List<OrderItemEntity> itemEntities = order.getItems().stream()
                .map(this::toOrderItemEntity)
                .collect(Collectors.toList());
            entity.setItems(itemEntities);
        }
        return entity;
    }
    
    // Enum mappings
    default OrderStatus mapToEnum(OrderEntity.OrderStatus entityStatus) {
        return entityStatus != null ? OrderStatus.valueOf(entityStatus.name()) : null;
    }
    
    default OrderEntity.OrderStatus mapToEntity(OrderStatus domainStatus) {
        return domainStatus != null ? OrderEntity.OrderStatus.valueOf(domainStatus.name()) : null;
    }
}