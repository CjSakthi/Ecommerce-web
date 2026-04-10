package com.example.ECommerce.Service;

import com.example.ECommerce.DTO.ApiResponse;
import com.example.ECommerce.DTO.OrderDTO;
import com.example.ECommerce.Model.Order;
import com.example.ECommerce.Repository.OrderRepository;
import com.example.ECommerce.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepo;

    // Place Order
    public Order placeOrder(OrderDTO dto) {

        Order order = new Order();
        order.setUserId(dto.getUserId());
        order.setTotalAmount(dto.getTotalAmount());

        return orderRepo.save(order);
    }

    // Get All
    public ApiResponse<List<Order>> getAllOrders() {

        List<Order> orders = orderRepo.findAll();

        if (orders.isEmpty()) {
            return new ApiResponse<>("success", "No orders found", orders);
        }

        return new ApiResponse<>("success", "Orders fetched successfully", orders);
    }
    // Get By Id
    public Order getOrderById(Long id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    // Delete
    public void deleteOrder(Long id) {
        orderRepo.deleteById(id);
    }
}