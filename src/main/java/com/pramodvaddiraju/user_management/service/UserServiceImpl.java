package com.pramodvaddiraju.user_management.service;

import com.pramodvaddiraju.user_management.dto.UserRequestDTO;
import com.pramodvaddiraju.user_management.dto.UserResponseDTO;
import com.pramodvaddiraju.user_management.entity.User;
import com.pramodvaddiraju.user_management.exceptions.ResourceNotFoundException;
import com.pramodvaddiraju.user_management.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{


    private UserRepository userRepository;
    private ModelMapper modelMapper;


    public UserServiceImpl(UserRepository userRepository, ModelMapper modelMapper){
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public UserResponseDTO createUser(UserRequestDTO userRequestDTODTO) {

        // Request to entity
        User user = modelMapper.map(userRequestDTODTO, User.class);

        // entity to database
        User savedUser = userRepository.save(user);

        // entity to response
        return  modelMapper.map(savedUser, UserResponseDTO.class);
    }

    @Override
    public Page<UserResponseDTO> getAllUsers(Pageable pageable) {

        // get paginated entitied from db
        Page<User> userPage = userRepository.findAll(pageable);
        return userPage.map( user -> modelMapper.map(user, UserResponseDTO.class));
    }





    @Override
    public UserResponseDTO getUserById(int id) {

        User user = userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Not found with id: " +id));
        return modelMapper.map(user, UserResponseDTO.class);
    }

    @Override
    public void deleteUserById(int id) {
        userRepository.deleteById(id);

    }
}
