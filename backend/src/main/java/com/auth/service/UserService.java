package com.auth.service;

import java.util.List;

import com.auth.dto.UserDto;

public interface UserService {

    UserDto getUserById(Long id);

    UserDto getUserByEmail(String email);

    List<UserDto> getAllUsers();

    void deleteUser(Long id);
}
