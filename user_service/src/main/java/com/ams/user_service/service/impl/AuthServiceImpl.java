package com.ams.user_service.service.impl;

import com.ams.user_service.config.JwtProvider;
import com.ams.user_service.dto.AuthResponse;
import com.ams.user_service.dto.UserDto;
import com.ams.user_service.exception.ResourceAlreadyExistsException;
import com.ams.user_service.exception.ResourceNotFoundException;
import com.ams.user_service.mapper.UserMapper;
import com.ams.user_service.model.User;
import com.ams.user_service.repository.UserRepository;
import com.ams.user_service.service.AuthService;
import com.ams.user_service.service.CustomUserDetailsService;
import com.ams.user_service.utils.UserRole;
import jakarta.transaction.SystemException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final CustomUserDetailsService customUserDetailsService;

    @Override
    public AuthResponse signup(UserDto request) throws SystemException {

        userRepository.findByEmail(request.getEmail()).orElseThrow(
                () -> new ResourceAlreadyExistsException("User with email " + request.getEmail() + " already exists")
        );

        if (request.getRole() == UserRole.ROLE_SYSTEM_ADMIN) {
            throw new SystemException("You cannot sign up system admins");
        }

        User newUser = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .fullName(request.getFullName())
                .phone(request.getPhone())
                .role(request.getRole())
                .createdAt(LocalDateTime.now())
                .lastLogin(LocalDateTime.now())
                .build();

        User savedUser = userRepository.save(newUser);

        Authentication authentication = new UsernamePasswordAuthenticationToken(savedUser.getEmail(), savedUser.getPassword());
        String jwt = jwtProvider.generateToken(
                authentication, savedUser.getId()
        );

        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwt(jwt);
        authResponse.setUser(UserMapper.toDto(savedUser));
        authResponse.setTitle("Welcome " + savedUser.getFullName());
        authResponse.setMessage("Registered Successfully");

        return authResponse;
    }

    @Override
    public AuthResponse login(String email, String password) {
        Authentication authentication = authenticate(email, password);
        User user = userRepository.findByEmail(email).orElseThrow(
                () -> new ResourceNotFoundException("User", "Email", email)
        );
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);

        String jwt = jwtProvider.generateToken(authentication, user.getId());
        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwt(jwt);
        authResponse.setUser(UserMapper.toDto(user));
        authResponse.setTitle("Welcome " + user.getFullName());
        authResponse.setMessage("LoggedIn Successfully");

        return null;
    }

    private Authentication authenticate(String email, String password) {
        UserDetails userDetails = customUserDetailsService.loadUserByUsername(email);
        if (!passwordEncoder.matches(password, userDetails.getPassword())) {
            throw new BadCredentialsException("Invalid credentials");
        }

        return new UsernamePasswordAuthenticationToken(
                userDetails,
                null,
                userDetails.getAuthorities()
        );
    }
}
