package com.jetbrains.service;

import com.jetbrains.dto.UserDTO;
import com.jetbrains.dto.request.UserRequestDTO;
import com.jetbrains.dto.response.UserResponseDTO;
import com.jetbrains.mapper.UserMapper;
import com.jetbrains.model.User;
import com.jetbrains.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserResponseDTO register(UserRequestDTO dto) {

        User user = userMapper.toEntity(dto);

        // Encrypt password
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        userRepository.save(user);

        return userMapper.toDto(user);
    }

    public User login(String username, String password) {

        User user = userRepository.findByUsername(username);

        if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return user;
    }
    public List<UserResponseDTO> getAllUsers() {

        List<User> users = userRepository.findAll();

        // Convert each User entity to UserResponseDTO
        return users.stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }
}


//@Slf4j
//@Service
//@Transactional
//public class UserService {
//    @Autowired
//    private UserRepository userRepo;
//
//    @Autowired
//    private ModelMapper modelMapper;
//    @Autowired
//    private UserRepository userRepository;
//
//    public List<UserDTO> getAllUsers() {
//        List<User>userList = userRepository.findAll();
//        return modelMapper.map(userList, new TypeToken<List<UserDTO>>(){}.getType());
//    }
//
//    public UserDTO saveUser(UserDTO userDTO) {
////        User user = new User();
////        user.setName(userDTO.getName());
//        log.info("Saving user: " + userDTO);
//        userRepo.save(modelMapper.map(userDTO, User.class));
//        return userDTO;
//    }
//
//    public UserDTO updateUser(UserDTO userDTO) {
//        User user = userRepo.save(modelMapper.map(userDTO, User.class));
//        return userDTO;
//    }
//
//    public String deleteUser(UserDTO userDTO) {
//        userRepo.delete(modelMapper.map(userDTO, User.class));
//        return "User Deleted";
//    }
//}
