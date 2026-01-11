package com.example.service.impl;

import com.example.dto.UserDto;
import com.example.dto.request.ChangeEmailRequest;
import com.example.dto.request.ChangeNameRequest;
import com.example.dto.request.ChangePasswordRequest;
import com.example.dto.request.RegisterRequest;
import com.example.entity.postgres.Role;
import com.example.entity.postgres.UUIDUser;
import com.example.entity.postgres.User;
import com.example.mapper.UserMapper;
import com.example.repository.jpa.UserRepositoryUUID;
import com.example.service.interfaces.UserService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
@AllArgsConstructor
public class UserServiceImplUUID{

    private final UserRepositoryUUID userRepository;
    private final UserFactory userFactory;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void createUser(RegisterRequest request, Role role) {
        UUIDUser newUser = UUIDUser.builder()
                .email(request.email())
                .nameUKR(request.nameUKR())
                .password(passwordEncoder.encode(request.password()))
                .role(role != null ? role : Role.UNDEFINED)
                .build();
        userRepository.save(newUser);
    }
    public List<UUIDUser> getAllUsers() {
        return userRepository.findAll();
    }
    @Transactional
    public void changePassword(ChangePasswordRequest request) {

    }

    @Transactional
    public void changeName(ChangeNameRequest request) {
    }

    @Transactional
    public void changeEmail(ChangeEmailRequest request) {

    }

    public Optional<UserDto> getUserByEmail(String email) {
        return Optional.empty();
    }
}