package com.jetbrains.controller;

import com.jetbrains.common.CommonResponse;
import com.jetbrains.dto.request.UserRequestDTO;
import com.jetbrains.dto.response.UserResponseDTO;
import com.jetbrains.model.User;
import com.jetbrains.service.UserService;
import com.jetbrains.utils.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@CrossOrigin
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public CommonResponse<UserResponseDTO> register(@RequestBody UserRequestDTO dto) {
        UserResponseDTO user = userService.register(dto);
        return ResponseUtil.created(user, "User registered successfully");
    }

    @PostMapping("/login")
    public CommonResponse<String> login(@RequestBody UserRequestDTO dto) {
        userService.login(dto.getUsername(), dto.getPassword());
        return ResponseUtil.success("SUCCESS", "Login successful");
    }
}
