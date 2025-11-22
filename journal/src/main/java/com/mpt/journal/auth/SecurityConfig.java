package com.mpt.journal.auth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final CustomUserDetailsService userDetailsService;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter,
                          CustomUserDetailsService userDetailsService) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // CSRF выключен — у тебя JWT + сессия, это нормально для веб-приложения
                .csrf(csrf -> csrf.disable())

                // Сессии нужны для Thymeleaf (храним JWT в сессии)
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                )

                // === Форма логина ===
                .formLogin(form -> form
                        .loginPage("/auth/login")           // твоя кастомная страница
                        .loginProcessingUrl("/auth/login")  // POST сюда будет обрабатывать Spring
                        .defaultSuccessUrl("/clients", true) // куда после успешного логина
                        .permitAll()
                )

                // === Логаут (САМОЕ ГЛАВНОЕ) ===
                .logout(logout -> logout
                        .logoutUrl("/logout")                    // POST /logout
                        .logoutSuccessUrl("/auth/login?logout")  // ← сюда редирект после выхода
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )

                // === Правила доступа ===
                .authorizeHttpRequests(auth -> auth
                        // Открытые ресурсы
                        .requestMatchers(
                                "/auth/login", "/auth/register",
                                "/login", "/register",           // на случай, если кто-то введёт старый путь
                                "/css/**", "/js/**", "/images/**", "/favicon.ico"
                        ).permitAll()

                        // Swagger
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()

                        // API для мобильных клиентов / React (если будет)
                        .requestMatchers("/api/auth/**").permitAll()

                        // Остальные правила
                        .requestMatchers("/reservations/**", "/tables/**")
                        .hasAnyRole("ADMIN", "WAITER", "MANAGER")

                        .requestMatchers("/clients/**", "/halls/**")
                        .hasAnyRole("ADMIN", "MANAGER")

                        .requestMatchers("/waiters/**", "/roles/**")
                        .hasRole("ADMIN")

                        // Всё остальное — только авторизованным
                        .anyRequest().authenticated()
                )

                // Твой JWT-фильтр (для поддержки токена из сессии и заголовка)
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}