package com.example.ECommerce.DTO;

import lombok.Data;

@Data
public class OrderDTO {
    private Long userId;
    private double totalAmount;
}