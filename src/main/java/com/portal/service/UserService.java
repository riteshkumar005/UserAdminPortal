package com.portal.service;


import com.portal.dto.LoginDTO;
import com.portal.dto.UserDTO;
import com.portal.entity.User;


import java.util.List;
import java.util.Optional;



public interface UserService {



    // Register new user
    UserDTO register(UserDTO userDTO);




    // Login authentication
    User login(LoginDTO loginDTO);




    // Get user by id
    Optional<UserDTO> findById(Long id);




    // Get user by email
    Optional<UserDTO> findByEmail(String email);




    // Get all users
    List<UserDTO> findAll();




    // Search users
    List<UserDTO> search(String keyword);




    // Update user
    UserDTO update(UserDTO userDTO);




    // Delete user
    boolean delete(Long id);




    // Check email exists
    boolean existsByEmail(String email);



}