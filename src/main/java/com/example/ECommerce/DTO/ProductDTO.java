package com.example.ECommerce.DTO;

import lombok.Data;

@Data
public class ProductDTO {

    private String name;
    private String description;
    private double price;
    private int stock;
}