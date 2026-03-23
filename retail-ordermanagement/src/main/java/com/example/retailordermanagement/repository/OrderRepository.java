package com.example.retailordermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import com.example.retailordermanagement.model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {



    List<Order> findByCustomerId(Long customerId);

    List<Order> findByStatus(String status);

    List<Order> findByOrderDateBetween(LocalDateTime startDate,
                                       LocalDateTime endDate);

    Optional<Order> findByOrderNumber(String orderNumber);
}
