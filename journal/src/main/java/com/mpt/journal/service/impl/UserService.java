package com.mpt.journal.service.impl;

//import com.mpt.journal.auth.JwtService;
import com.mpt.journal.entity.RoleEntity;
import com.mpt.journal.entity.UserEntity;
import com.mpt.journal.repository.RoleRepository;
import com.mpt.journal.repository.UserRepository;
import org.apache.catalina.User;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserDetailsService userDetailsService;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder,
                       UserDetailsService userDetailsService) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.userDetailsService = userDetailsService;
    }

    public void register(String username, String password, String roleName) {
        if (password.length() < 8 || !password.matches(".*[!@#$%^&*()].*")) {
            throw new IllegalArgumentException("Пароль должен быть не менее 8 символов и содержать спецсимвол");
        }

        RoleEntity role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new IllegalArgumentException("Роль не найдена: " + roleName));

        UserEntity user = new UserEntity();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password)); // ← ВАЖНО!
        user.setRole(role);

        userRepository.save(user);
    }

    public UserDetails authenticateUser(String username, String password) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);

        if (!passwordEncoder.matches(password, userDetails.getPassword())) {
            throw new BadCredentialsException("Неверный пароль");
        }

        return userDetails; // ← возвращаем UserDetails, а не User!
    }
}