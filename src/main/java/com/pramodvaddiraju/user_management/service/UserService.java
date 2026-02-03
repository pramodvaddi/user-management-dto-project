package com.pramodvaddiraju.user_management.service;

import com.pramodvaddiraju.user_management.dto.UserRequestDTO;
import com.pramodvaddiraju.user_management.dto.UserResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {

    UserResponseDTO createUser(UserRequestDTO userRequestDTODTO);
    Page<UserResponseDTO> getAllUsers(Pageable pageable);
    UserResponseDTO getUserById(int id);
    void deleteUserById(int id);
}
