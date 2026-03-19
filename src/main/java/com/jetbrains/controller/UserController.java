package com.jetbrains.controller;

import com.jetbrains.common.CommonResponse;
import com.jetbrains.dto.request.UserRequestDTO;
import com.jetbrains.dto.response.UserResponseDTO;
import com.jetbrains.mapper.UserMapper;
import com.jetbrains.repo.UserRepository;
import com.jetbrains.service.UserService;
import com.jetbrains.utils.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public CommonResponse<List<UserResponseDTO>> getAllUsers() {
        return ResponseUtil.success(userService.getAllUsers(), "Users fetched successfully");
    }
}