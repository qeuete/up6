package com.mpt.journal.rest;

import com.mpt.journal.dto.LoginRequestDto;
import com.mpt.journal.dto.UserRequestDto;
import com.mpt.journal.service.impl.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthRestController {

    private final UserService userService;

    public AuthRestController(UserService userService) {
        this.userService = userService;
    }

    @Async
    @PostMapping("/register")
    public ResponseEntity<Void> register(@Valid @RequestBody UserRequestDto dto) {
        userService.register(dto.username(), dto.password(), dto.role());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
