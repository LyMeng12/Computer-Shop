package com.example.shop.Service;

import com.example.shop.DTO.User.UserRequest;
import com.example.shop.DTO.User.UserResponse;
import com.example.shop.Entity.UserEntity;

import java.util.List;

public interface UserService {
    void save(UserRequest userRequest);
    void update(Long UserId, UserRequest userRequest);
    void delete(Long UserId);
    UserResponse getUser(Long UserId);
    List<UserResponse> getAllUsers();
}
