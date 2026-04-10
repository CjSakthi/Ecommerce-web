package com.example.ECommerce.Controller;

import com.example.ECommerce.DTO.ApiResponse;
import com.example.ECommerce.DTO.UserDTO;
import com.example.ECommerce.Model.User;
import com.example.ECommerce.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Register
    @PostMapping
    public User register(@RequestBody UserDTO dto) {
        return userService.registerUser(dto);
    }

    // Get All
    @GetMapping
    public ApiResponse<List<User>> getAllUsers() {
        return userService.getAllUsers();
    }

    // Get By Id
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully";
    }
}