package com.mpt.journal.controller;

import com.mpt.journal.auth.JwtService;
import com.mpt.journal.dto.LoginRequestDto;
import com.mpt.journal.service.impl.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;

    public AuthController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    // ========== THYMELEAF (для браузера) ==========
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginForm(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model
    ) {
        try {
            UserDetails userDetails = userService.authenticateUser(username, password);
            String token = jwtService.generateToken(userDetails);

            session.setAttribute("jwtToken", token);
            return "redirect:/clients";
        } catch (Exception e) {
            model.addAttribute("error", "Неверный логин или пароль");
            return "login";
        }
    }

    // ========== REST API (для Swagger, React, мобильных) ==========
    @PostMapping("/api-login")  // ← ЛУЧШЕ СДЕЛАТЬ ОТДЕЛЬНЫЙ ПУТЬ
    @ResponseBody
    public ResponseEntity<String> loginApi(@Valid @RequestBody LoginRequestDto dto) {
        UserDetails userDetails = userService.authenticateUser(dto.username(), dto.password());
        String token = jwtService.generateToken(userDetails);
        return ResponseEntity.ok(token);
    }

    // ========== Регистрация и логаут ==========
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String role,
            Model model
    ) {
        try {
            userService.register(username, password, role);
            return "redirect:/auth/login?success";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return "register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, HttpServletResponse response) {
        session.invalidate();
        SecurityContextHolder.clearContext();

        // Дополнительно удаляем JSESSIONID куку
        Cookie cookie = new Cookie("JSESSIONID", null);
        cookie.setPath("/");
        cookie.setMaxAge(0);
        response.addCookie(cookie);

        return "redirect:/auth/login?logout";  // ← теперь редиректит на существующий путь
    }
}