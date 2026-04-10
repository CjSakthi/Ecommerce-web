package com.example.ECommerce.Controller;

import com.example.ECommerce.DTO.ApiResponse;
import com.example.ECommerce.DTO.OrderDTO;
import com.example.ECommerce.Model.Order;
import com.example.ECommerce.Repository.OrderRepository;
import com.example.ECommerce.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;
    // Place Order
    @PostMapping
    public Order placeOrder(@RequestBody OrderDTO dto) {
        return orderService.placeOrder(dto);
    }

    // Get All
    @GetMapping
    public ApiResponse<List<Order>> getAllOrders() {
        return orderService.getAllOrders();
    }

    // Get By Id
    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
        return "Order deleted successfully";
    }
}