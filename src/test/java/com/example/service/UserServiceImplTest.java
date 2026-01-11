package com.example.service;

import com.example.dto.request.ChangeEmailRequest;
import com.example.dto.request.ChangeNameRequest;
import com.example.entity.postgres.Role;
import com.example.entity.postgres.User;
import com.example.repository.jpa.UserRepository;
import com.example.service.impl.UserServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void changeName_success() {
        User user = new User(
                1L,
                "userC",
                "UserUa",
                "...",
                Role.ADMIN);

        ChangeNameRequest request = new ChangeNameRequest(
                1L,
                "renameTest"
        );

        Mockito.when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        Mockito.when(userRepository.save(Mockito.any(User.class)))
                .thenReturn(user);

        userService.changeName(request);

        Assertions.assertEquals("renameTest", user.getNameUKR());

        Mockito.verify(userRepository).save(user);
    }

    @Test
    void changeEmail_failed(){
        ChangeEmailRequest request = new ChangeEmailRequest(
                1L,
                "renameEmailTest"
        );

        User user = new User(
                1L,
                "userC",
                "UserUa",
                "...",
                Role.ADMIN
        );

        Mockito.when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        Mockito.when(userRepository.save(Mockito.any(User.class)))
                .thenReturn(user);

        userService.changeEmail(request);

        Assertions.assertEquals("renameEmailTest", user.getEmail());

        Mockito.verify(userRepository).save(user);
    }
}