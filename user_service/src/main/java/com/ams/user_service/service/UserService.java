package com.ams.user_service.service;

import com.ams.user_service.dto.UserDto;
import com.ams.user_service.model.User;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserDto getUserByEmail (String email);
    UserDto getUserById(UUID id);
    List<UserDto> getAllUsers();
}
