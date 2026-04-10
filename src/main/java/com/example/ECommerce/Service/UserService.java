package com.example.ECommerce.Service;

import com.example.ECommerce.DTO.ApiResponse;
import com.example.ECommerce.DTO.UserDTO;
import com.example.ECommerce.Model.User;
import com.example.ECommerce.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    // Register User
    public User registerUser(UserDTO dto) {

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        return userRepo.save(user);
    }

    // Get All
    public ApiResponse<List<User>> getAllUsers() {

        List<User> users = userRepo.findAll();

        if (users.isEmpty()) {
            return new ApiResponse<>("success", "No users found", users);
        }

        return new ApiResponse<>("success", "Users fetched successfully", users);
    }

    // Get By Id
    public User getUserById(Long id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // Delete
    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }
}