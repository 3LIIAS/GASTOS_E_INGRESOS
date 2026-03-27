package com.Gestor.gastos.Auth.infrastructure;

import com.Gestor.gastos.Auth.application.LoginUseCase;
import com.Gestor.gastos.Auth.application.RegistroUseCase;
import com.Gestor.gastos.Auth.domain.PasswordEncoderPort;
import com.Gestor.gastos.Auth.domain.UsuarioRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public PasswordEncoderPort passwordEncoderPort(PasswordEncoder encoder) {
        return new PasswordEncoderPort() {
            @Override
            public String encode(String rawPassword) {
                return encoder.encode(rawPassword);
            }

            @Override
            public boolean matches(String rawPassword, String encodedPassword) {
                return encoder.matches(rawPassword, encodedPassword);
            }
        };
    }

    @Bean
    public RegistroUseCase registroUseCase(UsuarioRepository repository, PasswordEncoderPort encoderPort) {
        return new RegistroUseCase(repository, encoderPort);
    }

    @Bean
    public LoginUseCase loginUseCase(UsuarioRepository repository, PasswordEncoderPort encoderPort) {
        return new LoginUseCase(repository, encoderPort);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/*.html", "/css/**", "/js/**", "/favicon.ico").permitAll()
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/transacciones/**").permitAll() // Nueva ruta añadida
                        .requestMatchers("/api/movimientos/**").permitAll()
                        .requestMatchers("/api/notificaciones/**").permitAll()
                        .anyRequest().authenticated()
                );
        return http.build();
    }
}