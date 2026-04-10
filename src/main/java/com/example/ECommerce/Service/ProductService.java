package com.example.ECommerce.Service;

import com.example.ECommerce.DTO.ApiResponse;
import com.example.ECommerce.Model.Product;
import com.example.ECommerce.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.ECommerce.DTO.ProductDTO;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepo;

    // Add Product (DTO)
    public ApiResponse<Product> addProduct(ProductDTO dto) {

        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());

        Product saved = productRepo.save(product);

        return new ApiResponse<>("success", "Product added successfully", saved);
    }

    // Get All Products
    public ApiResponse<List<Product>> getAllProducts() {

        List<Product> products = productRepo.findAll();

        if (products.isEmpty()) {
            return new ApiResponse<>("success", "No products found", products);
        }

        return new ApiResponse<>("success", "Products fetched successfully", products);
    }

    // Get Product By Id
    public Product getProductById(Long id) {
        return productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // Update Product
    public Product updateProduct(Long id, ProductDTO dto) {

        Product product = getProductById(id);

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());

        return productRepo.save(product);
    }

    // Delete
    public void deleteProduct(Long id) {
        productRepo.deleteById(id);
    }
}