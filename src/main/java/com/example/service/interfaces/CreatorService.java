package com.example.service.interfaces;//package com.example.service.interfaces;

import com.example.dto.UserDto;
import com.example.entity.postgres.Role;

import java.util.List;
import java.util.Optional;

/**
 * Основні методи для Creator
 * @author vasylnosal
 */
public interface CreatorService {

    List<UserDto> getAllUsers();

    List<UserDto> getUsersByRole(Role role);

    Optional<UserDto> getUserByEmail(String email);

    void changeRoleOfUser(Long id, Role role);
}

//import com.example.dto.UserDto;
//import com.example.entity.postgres.Role;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//
//import java.util.Optional;
//
//public interface CreatorService {
//
//    Page<UserDto> getAllUsers(Pageable pageable);
//
//    Page<UserDto> getUsersByRole(Role role, Pageable pageable);
//
//    Optional<UserDto> getUserByEmail(String email);
//
//    void changeRoleOfUser(Long id, Role role);
//}
