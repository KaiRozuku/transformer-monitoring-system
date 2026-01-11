//package com.example.service.impl;
//
//import com.example.dto.UserDto;
//import com.example.entity.postgres.Role;
//import com.example.mapper.UserMapper;
//import com.example.repository.jpa.UserRepository;
//import com.example.service.interfaces.CreatorService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.stereotype.Service;
//
//import java.util.Optional;
//@RequiredArgsConstructor
//
//@Service
//public class CreatorServiceImpl implements CreatorService {
//
//    private final UserRepository userRepository;
//
//    @Override
//    public Page<UserDto> getAllUsers(Pageable pageable) {
//        return userRepository.findAll(pageable)
//                .map(UserMapper::fromUserToDto);
//    }
//
//    @Override
//    public Page<UserDto> getUsersByRole(Role role, Pageable pageable) {
//        return userRepository.findByRole(role, pageable)
//                .map(UserMapper::fromUserToDto);
//    }
//
//    @Override
//    public Optional<UserDto> getUserByEmail(String email) {
//        return userRepository
//                .findUserByEmail(email)
//                .map(UserMapper::fromUserToDto);
//    }
//
//    @Override
//    public void changeRoleOfUser(Long id, Role role) {
//        userRepository.findById(id).ifPresent(user -> {
//            user.setRole(role);
//            userRepository.save(user);
//        });
//    }
//}
package com.example.service.impl;

import com.example.dto.UserDto;
import com.example.entity.postgres.Role;
import com.example.entity.postgres.User;
import com.example.exception.UserNotFoundException;
import com.example.mapper.UserMapper;
import com.example.repository.jpa.UserRepository;
import com.example.service.interfaces.CreatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CreatorServiceImpl implements CreatorService {

    private final UserRepository userRepository;

    @Override
    public List<UserDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::fromUserToDto)
                .toList();
    }

    @Override
    public List<UserDto> getUsersByRole(Role role) {
        return userRepository.findAll().stream()
                .filter(x -> x.getRole().equals(role))
                .map(UserMapper::fromUserToDto)
                .toList();
    }

    @Override
    public Optional<UserDto> getUserByEmail(String email) {
        User user = userRepository.findUserByEmail(email)
                .orElseThrow(UserNotFoundException::new);
        return Optional.of(UserMapper.fromUserToDto(user));
    }

    @Override
    public void changeRoleOfUser(Long id, Role role) {
        User user = userRepository.findById(id)
                .orElseThrow(UserNotFoundException::new);
        user.setRole(role);
        userRepository.save(user);
    }
}