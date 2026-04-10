package com.example.ECommerce.Repository;

import com.example.ECommerce.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {}
