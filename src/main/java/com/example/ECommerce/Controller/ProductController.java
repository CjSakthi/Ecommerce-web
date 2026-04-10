package com.example.ECommerce.Controller;

import com.example.ECommerce.DTO.ApiResponse;
import com.example.ECommerce.DTO.ProductDTO;
import com.example.ECommerce.Model.Product;
import com.example.ECommerce.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // Add Product
    @PostMapping
    public ApiResponse<Product> addProduct(@RequestBody ProductDTO dto) {
        return productService.addProduct(dto);
    }
    // Get All
    @GetMapping
    public ApiResponse<List<Product>> getAllProducts() {
        return productService.getAllProducts();
    }

    // Get By Id
    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Update
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody ProductDTO dto) {
        return productService.updateProduct(id, dto);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Product deleted successfully";
    }
}