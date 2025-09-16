package com.example.crudapp.service;

import com.example.crudapp.dto.UserDto;

import java.util.List;

public interface UserService {
    UserDto createUser(UserDto userDto);
    UserDto updateUser(UserDto userDto);

    UserDto getById(Integer id);

    List<UserDto> getAll();

    void deleteUser(Integer id);
}
