package com.example.service;

import com.example.dto.UserDto;
import com.example.entity.postgres.Role;
import com.example.entity.postgres.User;
import com.example.exception.UserNotFoundException;
import com.example.repository.jpa.UserRepository;
import com.example.service.impl.CreatorServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class CreatorServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CreatorServiceImpl creatorService;

    @Test
    void getAllUsers_success() {
        User user1 = new User(1L, "userC", "UserUa", "...", Role.ADMIN);
        User user2 = new User(3L, "rnameUserJ", "UserJ", "...", Role.CREATOR);

        Mockito.when(userRepository.findAll())
                .thenReturn(List.of(user1, user2));
        List<UserDto> result = creatorService.getAllUsers();

        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals("userC", result.get(0).nameUKR());
        verify(userRepository, times(1)).findAll();
    }

    @Test
    void getUsersByRole_failed() {
        User user1 = new User(1L, "userC", "UserUa", "...", Role.ADMIN);
        User user2 = new User(3L, "rnameUserJ", "UserJ", "...", Role.CREATOR);

        Mockito.when(userRepository.findAll())
                .thenReturn(List.of(user1, user2));
        List<UserDto> creators = creatorService.getUsersByRole(Role.CREATOR);

        Assertions.assertEquals(1, creators.size());
        Assertions.assertEquals(Role.CREATOR, creators.get(0).role());
        verify(userRepository, times(1)).findAll();
    }

    @Test
    void getUserByEmail_success() {
        User user = new User(1L, "userC", "UserUa", "...", Role.ADMIN);
        Mockito.when(userRepository.findUserByEmail("UserUa"))
                .thenReturn(Optional.of(user));
        Optional<UserDto> result = creatorService.getUserByEmail("UserUa");
        Assertions.assertTrue(result.isPresent());
        Assertions.assertEquals("UserUa", result.get().email());
        verify(userRepository).findUserByEmail("UserUa");
    }

    @Test
    void getUserByEmail_notFound() {
        Mockito.when(userRepository.findUserByEmail("unknown@gmail.com"))
                .thenReturn(Optional.empty());
        Assertions.assertThrows(UserNotFoundException.class,
                () -> creatorService.getUserByEmail("unknown@gmail.com"));
    }

    @Test
    void changeRoleOfUser_success() {
        User user = new User(1L, "userC", "UserUa", "...", Role.ADMIN);
        Mockito.when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));
        creatorService.changeRoleOfUser(1L, Role.CREATOR);
        Assertions.assertEquals(Role.CREATOR, user.getRole());
        verify(userRepository).save(user);
    }

    @Test
    void changeRoleOfUser_notFound() {
        Mockito.when(userRepository.findById(1L))
                .thenReturn(Optional.empty());
        Assertions.assertThrows(UserNotFoundException.class,
                () -> creatorService.changeRoleOfUser(1L, Role.ADMIN));
    }
}