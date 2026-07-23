package com.noor.budget_ph.service;

import com.noor.budget_ph.dto.responsedto.UserDTO;
import com.noor.budget_ph.mapper.responsemapper.UserMapper;
import com.noor.budget_ph.model.User;
import com.noor.budget_ph.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    UserMapper userMapper;

    public UserDTO getUser(String name) {
        return userMapper.toDTO(userRepository.findByUsername(name));
    }

    public void registerUser(User user) throws Exception {
        if(userRepository.existsByUsername(user.getUsername())){
            throw new Exception("User already exists");
        }
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        User updatedUser =  userRepository.save(user);
        if(updatedUser == null){
            throw new NullPointerException("Failed to register user. Please try again!");
        }
    }
    public void changePassword(String name, String password){
        User user = userRepository.findByUsername(name);
        if(user == null){
            throw new NullPointerException("User doesn't exist");
        }
        String encodedPassword = passwordEncoder.encode(password);
        user.setPassword(encodedPassword);
        User updatedUser = userRepository.save(user);
        if(updatedUser == null){
            throw new NullPointerException("Failed to update password. Please try again!");
        }
    }
}
