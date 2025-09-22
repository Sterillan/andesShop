package co.com.sterillan.jpa.repository;

import co.com.sterillan.jpa.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface OrderJpaRepository extends JpaRepository<OrderEntity, UUID> {
    
    @Query("SELECT o FROM OrderEntity o WHERE o.customerId = :customerId ORDER BY o.createdAt DESC")
    List<OrderEntity> findByCustomerIdOrderByCreatedAtDesc(@Param("customerId") UUID customerId);
    
    @Query("SELECT o FROM OrderEntity o WHERE o.customerId = :customerId AND o.status = :status ORDER BY o.createdAt DESC")
    List<OrderEntity> findByCustomerIdAndStatus(@Param("customerId") UUID customerId, 
                                               @Param("status") OrderEntity.OrderStatus status);
    
    @Query("SELECT o FROM OrderEntity o WHERE o.status = :status ORDER BY o.createdAt DESC")
    List<OrderEntity> findByStatus(@Param("status") OrderEntity.OrderStatus status);
    
    @Query("SELECT o FROM OrderEntity o WHERE o.createdAt BETWEEN :startDate AND :endDate ORDER BY o.createdAt DESC")
    List<OrderEntity> findByCreatedAtBetween(@Param("startDate") LocalDateTime startDate, 
                                           @Param("endDate") LocalDateTime endDate);
}