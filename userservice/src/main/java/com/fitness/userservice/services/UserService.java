package com.fitness.userservice.services;


import com.fitness.userservice.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public boolean existByUserId(String userId) {
        return userRepository.existsById(userId);
    }
}
