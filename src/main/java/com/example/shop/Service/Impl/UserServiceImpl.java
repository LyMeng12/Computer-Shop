package com.example.shop.Service.Impl;

import com.example.shop.DTO.User.UserRequest;
import com.example.shop.DTO.User.UserResponse;
import com.example.shop.Entity.UserEntity;
import com.example.shop.Repository.UserRepository;
import com.example.shop.Service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void save(UserRequest userRequest) {
        UserEntity user = new UserEntity();
        user.setUsername(userRequest.getUserName());
        user.setPassword(userRequest.getPassword());
        user.setRoles(userRequest.getRoles());
        userRepository.save(user);
    }

    @Override
    public void update(Long UserId, UserRequest userRequest) {
        Optional<UserEntity> user = userRepository.findById(UserId);
        if (user.isEmpty()) {
            log.info("User not found",UserId);
        }
        UserEntity user1 = user.get();
        user1.setUsername(userRequest.getUserName());
        user1.setPassword(userRequest.getPassword());
        user1.setRoles(userRequest.getRoles());
        userRepository.save(user1);
    }

    @Override
    public void delete(Long UserId) {
        Optional<UserEntity> user = userRepository.findById(UserId);
        if (user.isEmpty()) {
            log.info("User not found",UserId);
        }
        userRepository.deleteById(UserId);
    }

    @Override
    public UserResponse getUser(Long UserId) {
        Optional<UserEntity> user = userRepository.findById(UserId);
        if (user.isEmpty()) {
            log.info("User not found",UserId);
            return null;
        }
        UserResponse userResponse = new UserResponse();
        userResponse.setUserId(UserId);
        userResponse.setUserName(user.get().getUsername());
        userResponse.setPassword(user.get().getPassword());
        userResponse.setRoles(user.get().getRoles());
        return userResponse;
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return List.of();
    }
}
